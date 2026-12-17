package com.emad.detective100

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.emad.detective100.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var allCases: List<DetectiveCase>
    private lateinit var engine: LogicalDetectiveEngine

    private val prefs by lazy {
        getSharedPreferences("detective_100_prefs", Context.MODE_PRIVATE)
    }

    private var maxUnlockedIndex = 0
    private var solvedIndices = mutableSetOf<Int>()
    private var unlockAll = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        allCases = CasesGenerator100.generateAll(100)
        engine = LogicalDetectiveEngine(allCases)

        loadProgress()
        engine.jumpToCase(
            index = prefs.getInt("last_case_index", 0).coerceIn(0, allCases.lastIndex),
            maxUnlockedIndex = maxUnlockedIndex,
            unlockAll = unlockAll
        )

        binding.btnUnlockAll.setOnClickListener {
            unlockAll = !unlockAll
            saveProgress()
            render()
        }

        binding.btnResetProgress.setOnClickListener {
            resetProgress()
        }

        render()
    }

    private fun loadProgress() {
        maxUnlockedIndex = prefs.getInt("max_unlocked", 0)
        unlockAll = prefs.getBoolean("unlock_all", false)
        val savedSolved = prefs.getStringSet("solved_set", emptySet()) ?: emptySet()
        solvedIndices = savedSolved.mapNotNull { it.toIntOrNull() }.toMutableSet()
    }

    private fun saveProgress() {
        prefs.edit()
            .putInt("last_case_index", engine.currentCaseIndex)
            .putInt("max_unlocked", maxUnlockedIndex)
            .putBoolean("unlock_all", unlockAll)
            .putStringSet("solved_set", solvedIndices.map { it.toString() }.toSet())
            .apply()
    }

    private fun resetProgress() {
        maxUnlockedIndex = 0
        unlockAll = false
        solvedIndices.clear()
        prefs.edit().clear().apply()
        engine.jumpToCase(0, maxUnlockedIndex = 0, unlockAll = false)
        render()
    }

    private fun render() {
        val current = engine.currentCase
        val total = allCases.size

        binding.tvCaseCounter.text = "قضية ${current.number} / $total"
        binding.tvSolvedStats.text = "المحلول: ${solvedIndices.size} / $total"
        binding.btnUnlockAll.text = if (unlockAll) "إغلاق غير المفتوحة" else "فتح الكل"

        binding.tvCaseTitle.text = current.title
        binding.tvSetting.text = current.setting
        binding.tvNarrative.text = current.narrative

        // عرض الأدلة المكتشفة
        val collected = engine.collectedClues
        binding.tvCluesList.text = if (collected.isEmpty()) {
            "• لا توجد أدلة بعد (اجمع دليلين على الأقل)"
        } else {
            collected.joinToString("\n") { "• ${it.title}: ${it.detail}" }
        }

        // عرض رسالة الحالة إن وجدت
        if (engine.statusMessage.isNotBlank()) {
            binding.tvStatusMessage.visibility = View.VISIBLE
            binding.tvStatusMessage.text = engine.statusMessage
        } else {
            binding.tvStatusMessage.visibility = View.GONE
        }

        // بناء أزرار المرحلة الحالية
        binding.choicesContainer.removeAllViews()

        when (engine.phase) {
            CasePhase.BRIEFING -> {
                binding.tvPhaseTitle.text = "بداية القضية — اقرأ القصة وأقوال المشتبه بهم:"
                addActionButton("بدء التحقيق وجمع الأدلة", "#0284C7") {
                    engine.startInvestigation()
                    render()
                }
            }

            CasePhase.INVESTIGATING -> {
                binding.tvPhaseTitle.text = "اختر دليلًا لفحصه (${collected.size} / ${current.clues.size}):"
                val collectedIds = collected.map { it.id }.toSet()

                current.clues.forEach { clue ->
                    val alreadyFound = clue.id in collectedIds
                    val label = if (alreadyFound) "✅ ${clue.title} (تم الفحص)" else "🔍 فحص: ${clue.title}"
                    addActionButton(label, if (alreadyFound) "#1E293B" else "#182540") {
                        engine.inspectClue(clue.id)
                        render()
                    }
                }

                if (engine.canMoveToDeduction) {
                    addActionButton("الانتقال إلى الاستنتاج المنطقي ⬅️", "#0284C7") {
                        engine.moveToDeduction()
                        render()
                    }
                }
            }

            CasePhase.DEDUCTION -> {
                binding.tvPhaseTitle.text = current.deductionPrompt
                current.deductionOptions.forEachIndexed { index, optionText ->
                    addActionButton(optionText, "#182540") {
                        engine.submitDeduction(index)
                        render()
                    }
                }
            }

            CasePhase.ACCUSATION -> {
                binding.tvPhaseTitle.text = "بناءً على الأدلة والاستنتاج، من المسؤول عن القضية؟"
                current.suspects.forEach { suspect ->
                    addActionButton("اتهام: ${suspect.name} (${suspect.role})", "#182540") {
                        val won = engine.accuseSuspect(suspect.name)
                        if (won) {
                            solvedIndices.add(engine.currentCaseIndex)
                            if (engine.currentCaseIndex + 1 < allCases.size) {
                                maxUnlockedIndex = maxOf(maxUnlockedIndex, engine.currentCaseIndex + 1)
                            }
                            saveProgress()
                        }
                        render()
                    }
                }
            }

            CasePhase.SOLVED -> {
                binding.tvPhaseTitle.text = "تم حل القضية بنجاح!"
                if (engine.currentCaseIndex + 1 < allCases.size) {
                    addActionButton("الانتقال إلى القضية #${current.number + 1} ⬅️", "#16A34A") {
                        engine.goToNextCase()
                        saveProgress()
                        render()
                    }
                }
                addActionButton("إعادة القضية", "#182540") {
                    engine.retryCase()
                    render()
                }
            }

            CasePhase.FAILED -> {
                binding.tvPhaseTitle.text = "الاستنتاج أو الاتهام غير صحيح"
                addActionButton("إعادة التحقيق في هذه القضية", "#B91C1C") {
                    engine.retryCase()
                    render()
                }
            }
        }
    }

    private fun addActionButton(text: String, bgHex: String, onClick: () -> Unit) {
        val btn = Button(this).apply {
            this.text = text
            isAllCaps = false
            gravity = Gravity.START or Gravity.CENTER_VERTICAL
            setTextColor(Color.parseColor("#F8FAFC"))
            textSize = 14f
            backgroundTintList = ColorStateList.valueOf(Color.parseColor(bgHex))
            setPadding(36, 28, 36, 28)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 20
            }
            layoutParams = params
            setOnClickListener { onClick() }
        }
        binding.choicesContainer.addView(btn)
    }
}
