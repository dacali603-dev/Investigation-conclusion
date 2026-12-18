package com.emad.detective100

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

data class DetectiveCase(
    val id: Int,
    val title: String,
    val story: String,
    val clues: List<String>,
    val alibis: Map<String, String>,
    val suspect: String,
    val deduction: String
)

object CasesGenerator100 {
    private val names = listOf(
        "سالم", "ليلى", "طارق", "نادية", "كريم",
        "منى", "عادل", "هدى", "رامي", "سمر"
    )
    private val locations = listOf(
        "الأرشيف", "المختبر", "الحديقة الخلفية", "قاعة العرض", "المخزن",
        "القبو", "مكتب المدير", "غرفة الخوادم", "المرآب", "الشرفة"
    )
    private val items = listOf(
        "الملف السري", "الخاتم الأثري", "المفتاح النحاسي", "اللوحة الزيتية", "القرص المشفر",
        "ساعة الجيب", "دفتر الحسابات", "التمثال الصغير", "الرسالة الأصلية", "بطاقة الدخول"
    )
    private val times = listOf(
        "8:15 مساءً", "9:00 مساءً", "9:40 مساءً", "10:10 مساءً", "10:50 مساءً", "11:20 مساءً"
    )
    private val traceClues = listOf(
        "كاميرا الممر سجلت عبور ظل واحد قبل انقطاع الكهرباء بدقيقتين.",
        "بطاقة الدخول استُخدمت من الداخل دون تسجيل خروج في البوابة الرئيسية.",
        "بصمة حبر حديثة وُجدت على حافة الدرج المكسور.",
        "سجل المكالمات يُظهر اتصالًا قصيرًا قبل إطفاء الأنوار.",
        "النافذة كانت مواربة من الداخل رغم إغلاق المزلاج الخارجي."
    )

    fun generateCases(): List<DetectiveCase> {
        return (1..100).map { i ->
            val culprit = names[i % names.size]
            val witnessA = names[(i + 2) % names.size]
            val witnessB = names[(i + 5) % names.size]
            val location = locations[(i * 3) % locations.size]
            val item = items[i % items.size]
            val time = times[i % times.size]

            val story = buildString {
                append("في تمام الساعة $time، أُبلغ عن اختفاء «$item» من داخل $location. ")
                append("لم يكن هناك أثر لكسر القفل الخارجي، مما يرجّح أن الفاعل كان ضمن الموجودين أثناء التحقيق رقم $i. ")
                append("استجوب المحقق ثلاثة أشخاص: $culprit، $witnessA، و$witnessB.")
            }

            val alibis = linkedMapOf(
                culprit to "ادّعى أنه لم يغادر الاستراحة طوال الليلة، لكن حارس الأمن رآه قرب $location قبل $time.",
                witnessA to "أفاد أنه كان يراجع التقارير في الطابق العلوي وأكد شهود وجوده هناك.",
                witnessB to "ذكر أنه كان يتحدث في الهاتف بالخارج، وتطابق سجل المكالمات مع وقته."
            )

            val clues = listOf(
                traceClues[i % traceClues.size],
                "إفادة $witnessA متماسكة ولا تتعارض مع كشوف الحضور.",
                "إفادة $witnessB مدعومة بسجل زمني واضح.",
                "التناقض المباشر ظهر في رواية $culprit حول تواجده قرب $location."
            )

            val deduction = "استبعاد $witnessA و$witnessB لثبوت قرائنهما، بينما يثبت تعارض عذر $culprit مع رصده قرب $location أنه المسؤول عن إخفاء $item."

            DetectiveCase(
                id = i,
                title = "قضية $item",
                story = story,
                clues = clues,
                alibis = alibis,
                suspect = culprit,
                deduction = deduction
            )
        }
    }
}

object LogicalDetectiveEngine {
    fun evaluateGuess(caseItem: DetectiveCase, chosenSuspect: String): String {
        return if (chosenSuspect == caseItem.suspect) {
            "إصابة دقيقة! المشتبه به هو ${caseItem.suspect}.\n${caseItem.deduction}"
        } else {
            "استنتاج غير مكتمل: اخترت $chosenSuspect، لكن الأدلة لا تدينه.\n${caseItem.deduction}"
        }
    }
}

class MainActivity : AppCompatActivity() {

    private var currentIndex = 0
    private val cases: List<DetectiveCase> by lazy { CasesGenerator100.generateCases() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bgColor = Color.parseColor("#12151C")
        val cardColor = Color.parseColor("#1C2230")
        val textMain = Color.parseColor("#F1F5F9")
        val textMuted = Color.parseColor("#CBD5E1")
        val accent = Color.parseColor("#38BDF8")

        val scrollView = ScrollView(this).apply { setBackgroundColor(bgColor) }
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 44, 36, 56)
        }

        val titleView = TextView(this).apply {
            textSize = 22f
            setTextColor(accent)
            setPadding(0, 0, 0, 12)
        }

        val storyView = TextView(this).apply {
            textSize = 16f
            setTextColor(textMain)
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(28, 24, 28, 24)
        }

        val alibisTitle = TextView(this).apply {
            text = "أقوال المشتبه بهم"
            textSize = 17f
            setTextColor(accent)
            setPadding(0, 28, 0, 10)
        }

        val alibisView = TextView(this).apply {
            textSize = 15f
            setTextColor(textMuted)
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(28, 20, 28, 20)
        }

        val cluesTitle = TextView(this).apply {
            text = "الأدلة والقرائن"
            textSize = 17f
            setTextColor(accent)
            setPadding(0, 24, 0, 10)
        }

        val cluesView = TextView(this).apply {
            textSize = 15f
            setTextColor(textMain)
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(28, 20, 28, 20)
        }

        val guessTitle = TextView(this).apply {
            text = "اختر المشتبه به قبل كشف الاستنتاج"
            textSize = 16f
            setTextColor(textMain)
            setPadding(0, 28, 0, 12)
        }

        val choicesContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val resultView = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.parseColor("#86EFAC"))
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(28, 22, 28, 22)
            visibility = View.GONE
        }

        val btnShowSolution = Button(this).apply {
            text = "إظهار الاستنتاج الكامل"
        }

        val btnNextCase = Button(this).apply {
            text = "القضية التالية"
        }

        val spacer = View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                18
            )
        }

        fun renderCase() {
            val item = cases[currentIndex]
            titleView.text = "قضية ${item.id} / 100 — ${item.title}"
            storyView.text = item.story
            alibisView.text = item.alibis.entries.joinToString("\n\n") { (person, alibi) ->
                "• $person: $alibi"
            }
            cluesView.text = item.clues.joinToString("\n") { "• $it" }
            resultView.visibility = View.GONE
            resultView.text = ""

            choicesContainer.removeAllViews()
            item.alibis.keys.forEach { person ->
                val btn = Button(this).apply {
                    text = "اتهام: $person"
                    setOnClickListener {
                        resultView.text = LogicalDetectiveEngine.evaluateGuess(item, person)
                        resultView.visibility = View.VISIBLE
                    }
                }
                choicesContainer.addView(btn)
            }
        }

        btnShowSolution.setOnClickListener {
            val item = cases[currentIndex]
            resultView.text = "المشتبه به: ${item.suspect}\n${item.deduction}"
            resultView.visibility = View.VISIBLE
        }

        btnNextCase.setOnClickListener {
            currentIndex = (currentIndex + 1) % cases.size
            renderCase()
            scrollView.scrollTo(0, 0)
        }

        container.addView(titleView)
        container.addView(storyView)
        container.addView(alibisTitle)
        container.addView(alibisView)
        container.addView(cluesTitle)
        container.addView(cluesView)
        container.addView(guessTitle)
        container.addView(choicesContainer)
        container.addView(spacer)
        container.addView(btnShowSolution)
        container.addView(btnNextCase)
        container.addView(resultView)

        scrollView.addView(container)
        setContentView(scrollView)

        renderCase()
    }
}
