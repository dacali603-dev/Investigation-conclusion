package com.emad.detective100

import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject

data class DetectiveCase(
    val id: Int,
    val author: String,
    val title: String,
    val story: String,
    val questions: List<String>,
    val suspects: List<String>,
    val culprit: String,
    val hint: String,
    val deduction: String,
    val isUserAdded: Boolean = false
)

object ClassicCasesLibrary {
    fun getCases(): List<DetectiveCase> = listOf(
        DetectiveCase(
            id = 1,
            author = "شارلوك هولمز",
            title = "عصبة ذوي الشعر الأحمر",
            story = "استأجر جابيز ويلسون شابًا يُدعى فينسنت سبالدينغ لمساعدته في محل الرهن، بينما كان دنكان روس يدير «عصبة ذوي الشعر الأحمر» التي أبعدت ويلسون عن محله لساعات يومية. لاحظ هولمز أن المتجر ملاصق لفرع البنك، وأن ركبتي بنطال سبالدينغ متسختان ومهترئتان بشكل غير عادي من كثرة الجلوس في القبو.",
            questions = listOf(
                "؟ من كان يستفيد من غياب جابيز ويلسون في ساعات محددة؟",
                "؟ ما الذي يفسّر اتساخ ركبتي سبالدينغ داخل القبو المواجه للبنك؟"
            ),
            suspects = listOf("فينسنت سبالدينغ (جون كلاي)", "جابيز ويلسون", "دنكان روس"),
            culprit = "فينسنت سبالدينغ (جون كلاي)",
            hint = "أعد قراءة القصة: ركّز على من كان في القبو وتطابق أثر ركبتيه مع اتجاه البنك.",
            deduction = "سبالدينغ هو «جون كلاي»؛ استغل العصبة لإبعاد صاحب المحل وحفر نفق من القبو إلى خزنة البنك."
        ),
        DetectiveCase(
            id = 2,
            author = "شارلوك هولمز",
            title = "فضيحة في بوهيميا",
            story = "حاول ملك بوهيميا استعادة صورته من مغنية الأوبرا إيرين أدلر، فاستعان هولمز بمحاميها غودفري نورتون وحيلة «حريق وهمي» أمام شباكها بينما يراقب حارس القصر الخارج. عند صيحة الحريق لم تلتفت إيرين للمال، بل اندفعت مباشرة نحو لوحة جدارية بعينها.",
            questions = listOf(
                "؟ إلى أين اتجهت غريزة إيرين لحظة صيحة الحريق؟",
                "؟ هل كان لحارس القصر أو المحامي علم مسبق بالمخبأ الجداري؟"
            ),
            suspects = listOf("إيرين أدلر", "غودفري نورتون", "حارس القصر"),
            culprit = "إيرين أدلر",
            hint = "أعد قراءة القصة: من الذي كشف مكان الصورة بنفسه تحت ضغط الحيلة؟",
            deduction = "إيرين أدلر خبأت الصورة خلف الجدار، ثم أدركت الفخ ونقلت الصورة وغادرت قبل وصول الملك."
        ),
        DetectiveCase(
            id = 3,
            author = "شارلوك هولمز",
            title = "عصابة الرقعة المرقطة",
            story = "بعد وفاة شقيقتها في غرفة مقفلة من الداخل، لجأت هيلين ستونر إلى هولمز متخوفة من عمّها د. غريمسباي رويلوت الذي يرفض إصلاح الجدار الفاصل ويحتفظ بحيوانات غريبة، بينما اكتفى الطبيب المحلي بتقرير عابر. قرب فتحة التهوية بين الغرفتين وُجد حبل متدلٍ وصحن حليب.",
            questions = listOf(
                "؟ ما وظيفة فتحة التهوية وصحن الحليب بين الغرفتين؟",
                "؟ من يملك السيطرة الكاملة على الغرفة المجاورة؟"
            ),
            suspects = listOf("د. غريمسباي رويلوت", "هيلين ستونر", "الطبيب المحلي"),
            culprit = "د. غريمسباي رويلوت",
            hint = "أعد قراءة القصة: اربط بين الحليب والفتحة ومن يملك سلطة على الغرفة المجاورة.",
            deduction = "د. رويلوت أرسل أفعى سامة عبر فتحة التهوية مستغلًا الحليب والصفير لتصفية وريثته."
        ),
        DetectiveCase(
            id = 4,
            author = "أغاثا كريستي",
            title = "جريمة في قطار الشرق السريع",
            story = "قُتل صامويل راتشيت داخل مقصورته المغلقة أثناء توقف القطار، وحامت الشبهات حول ركاب العربة ومفتش الشرطة المحلي. الطعنات الاثنتا عشرة لم تكن بقوة واحدة، بل تراوحت بين الضعف والشدة، وكل راكب كان يرتبط بخيط خفي بقضية «أرمسترونغ» القديمة.",
            questions = listOf(
                "؟ لماذا اختلفت قوة الطعنات وعمقها في جسد الضحية؟",
                "؟ هل يفسّر فعل فرد واحد وجود روابط متقاطعة لعدة ركاب؟"
            ),
            suspects = listOf("ركاب العربة مجتمعون (تواطؤ جماعي)", "صامويل راتشيت وحده", "مفتش الشرطة المحلي"),
            culprit = "ركاب العربة مجتمعون (تواطؤ جماعي)",
            hint = "أعد قراءة القصة: قارن بين تنوع الطعنات وتاريخ الضحية مع ركاب العربة.",
            deduction = "تواطؤ ركاب العربة مجتمعين يفسّر اختلاف الطعنات وتطابق الدافع الانتقامي."
        ),
        DetectiveCase(
            id = 5,
            author = "أغاثا كريستي",
            title = "مقتل روجر أكرويد",
            story = "قُتل روجر أكرويد في مكتبه بعد قراءة رسالة تفضح مبتزًا، وتوجهت الأنظار نحو رالف باتون والخادم باركر، بينما كان الدكتور شيبرد — الراوي نفسه — يدوّن التحقيق ويُخفي دقائق حاسمة عن توقيت المكالمة والوصول.",
            questions = listOf(
                "؟ أي ثغرة زمنية تظهر عند مراجعة رواية الراوي؟",
                "؟ لماذا يهم إخفاء الرسالة وتفاصيل الوقت لمن يكتب السجل؟"
            ),
            suspects = listOf("الدكتور شيبرد (الراوي)", "رالف باتون", "الخادم باركر"),
            culprit = "الدكتور شيبرد (الراوي)",
            hint = "أعد قراءة القصة: من يتحكم في سرد الوقائع ويملك فرصة إخفاء الثغرة؟",
            deduction = "الدكتور شيبرد هو القاتل؛ استغل موقعه كراوٍ لتضليل التحقيق."
        ),
        DetectiveCase(
            id = 6,
            author = "أغاثا كريستي",
            title = "ثم لم يبق أحد",
            story = "دُعي عشرة غرباء إلى جزيرة معزولة وبدأوا بالموت واحدًا تلو الآخر، وسط شكوك حول طبيب الجزيرة والخادم، بينما كان القاضي وارغريف يدرس كل ذنب لم يُعاقَب عليه قانونًا. في النهاية بقيت الجريمة الأخيرة بلا منفذ ظاهر في الغرفة.",
            questions = listOf(
                "؟ من يمتلك عقلية «المحاكمة» والترتيب الدقيق للمسرح؟",
                "؟ كيف تُدبَّر النهاية حين يبدو أن الجميع قد سقطوا؟"
            ),
            suspects = listOf("القاضي وارغريف", "طبيب الجزيرة", "الخادم"),
            culprit = "القاضي وارغريف",
            hint = "أعد قراءة القصة: من صمّم مسرح الجريمة كحكم قضائي متسلسل؟",
            deduction = "القاضي وارغريف هو العقل المدبر الذي نظّم القتل المتسلسل في الجزيرة."
        ),
        DetectiveCase(
            id = 7,
            author = "لغز منطقي كلاسيكي",
            title = "وصية الساعات الثلاث",
            story = "ترك تاجر ثلاث ساعات متطابقة لأبنائه الثلاثة لقياس أمانة الوقت. ادّعى الابن الأوسط أن ساعته تأخرت بسبب الزحام في الطريق، بينما قدّم الابن الأكبر والأصغر قراءة متطابقة، مع أن الساعة الميكانيكية لا تتأثر بالازدحام.",
            questions = listOf(
                "؟ هل يغيّر ازدحام الطريق عقارب ساعة ميكانيكية؟",
                "؟ ما الغرض من تبرير التأخير بعذر غير فيزيائي؟"
            ),
            suspects = listOf("الابن الأوسط", "الابن الأكبر", "الابن الأصغر"),
            culprit = "الابن الأوسط",
            hint = "أعد قراءة القصة: أي عذر يخلط بين الوقت الفعلي وحركة الساعة؟",
            deduction = "عذر الابن الأوسط غير منطقي؛ فالساعة لا تتأخر بالزحام، مما كشف محاولته إخفاء تأخره."
        ),
        DetectiveCase(
            id = 8,
            author = "لغز منطقي كلاسيكي",
            title = "الرسالة المبتورة",
            story = "وُجدت رسالة انتحار على مكتب المدير المتوفى، فظن محاسب الفرع أنها نهاية طبيعية، لكن الورقة كانت مقصوصة من الأعلى والأسفل وحرف «ت» فيها يحمل نفس زاوية عطل آلة مكتب السكرتير الذي كان يحتفظ بالملف المالي المفقود.",
            questions = listOf(
                "؟ ما الدليل المادي الذي يربط النص بشخص حيّ؟",
                "؟ من كان يملك مصلحة في إغلاق الملف سريعًا؟"
            ),
            suspects = listOf("السكرتير (معدّ الرسالة)", "المدير المتوفى", "محاسب الفرع"),
            culprit = "السكرتير (معدّ الرسالة)",
            hint = "أعد قراءة القصة: ابحث عن أثر الآلة الكاتبة والملف المفقود.",
            deduction = "تطابق عطل الطباعة مع مكتب السكرتير كشف أن الرسالة زُوّرت للتمويه."
        )
    )
}

class MainActivity : AppCompatActivity() {

    private val prefs by lazy {
        getSharedPreferences("detective_classics_prefs", Context.MODE_PRIVATE)
    }

    private val baseCases: List<DetectiveCase> by lazy { ClassicCasesLibrary.getCases() }
    private val allCases = mutableListOf<DetectiveCase>()

    private var currentIndex = 0
    private var attemptsOnCurrentCase = 0

    private lateinit var headerView: TextView
    private lateinit var progressView: TextView
    private lateinit var storyView: TextView
    private lateinit var questionsContainer: LinearLayout
    private lateinit var revealedQuestionsView: TextView
    private lateinit var choicesContainer: LinearLayout
    private lateinit var feedbackView: TextView
    private lateinit var btnRevealDeduction: Button
    private lateinit var btnDeleteCustom: Button
    private lateinit var scrollView: ScrollView

    private val bgColor = Color.parseColor("#11151C")
    private val cardColor = Color.parseColor("#1B2230")
    private val textMain = Color.parseColor("#F8FAFC")
    private val textMuted = Color.parseColor("#CBD5E1")
    private val accent = Color.parseColor("#38BDF8")
    private val warnColor = Color.parseColor("#FCA5A5")
    private val okColor = Color.parseColor("#86EFAC")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        reloadCases()
        currentIndex = prefs.getInt("last_index", 0).coerceIn(0, (allCases.size - 1).coerceAtLeast(0))

        scrollView = ScrollView(this).apply { setBackgroundColor(bgColor) }
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 44, 36, 56)
        }

        headerView = TextView(this).apply {
            textSize = 20f
            setTextColor(accent)
            setPadding(0, 0, 0, 6)
        }

        progressView = TextView(this).apply {
            textSize = 13f
            setTextColor(textMuted)
            setPadding(0, 0, 0, 16)
        }

        storyView = TextView(this).apply {
            textSize = 16f
            setTextColor(textMain)
            setLineSpacing(10f, 1.18f)
            setBackgroundColor(cardColor)
            setPadding(28, 24, 28, 24)
        }

        questionsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 16, 0, 8)
        }

        revealedQuestionsView = TextView(this).apply {
            textSize = 15f
            setTextColor(textMuted)
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(24, 18, 24, 18)
            visibility = View.GONE
        }

        val choicesLabel = TextView(this).apply {
            text = "من المتهم؟"
            textSize = 16f
            setTextColor(accent)
            setPadding(0, 22, 0, 10)
        }

        choicesContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        feedbackView = TextView(this).apply {
            textSize = 15f
            setLineSpacing(8f, 1.15f)
            setBackgroundColor(cardColor)
            setPadding(28, 22, 28, 22)
            visibility = View.GONE
        }

        btnRevealDeduction = Button(this).apply {
            text = "عرض الاستنتاج الكامل (بعد محاولة واحدة)"
            isEnabled = false
        }

        val btnPrev = Button(this).apply { text = "القضية السابقة" }
        val btnNext = Button(this).apply { text = "القضية التالية" }
        val btnAddCase = Button(this).apply { text = "+ إضافة قصة جديدة" }
        val btnExportJson = Button(this).apply { text = "معاينة / استيراد JSON" }

        btnDeleteCustom = Button(this).apply {
            text = "حذف هذه القصة المضافة"
            visibility = View.GONE
        }

        val spacer = View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                16
            )
        }

        btnRevealDeduction.setOnClickListener {
            val item = allCases[currentIndex]
            feedbackView.setTextColor(okColor)
            feedbackView.text = "المتهم: ${item.culprit}\n${item.deduction}"
            feedbackView.visibility = View.VISIBLE
        }

        btnPrev.setOnClickListener {
            if (allCases.isEmpty()) return@setOnClickListener
            currentIndex = (currentIndex - 1 + allCases.size) % allCases.size
            renderCase()
            scrollView.scrollTo(0, 0)
        }

        btnNext.setOnClickListener {
            if (allCases.isEmpty()) return@setOnClickListener
            currentIndex = (currentIndex + 1) % allCases.size
            renderCase()
            scrollView.scrollTo(0, 0)
        }

        btnAddCase.setOnClickListener { showAddCaseDialog() }
        btnExportJson.setOnClickListener { showJsonBackupDialog() }
        btnDeleteCustom.setOnClickListener { deleteCurrentCustomCase() }

        container.addView(headerView)
        container.addView(progressView)
        container.addView(storyView)
        container.addView(questionsContainer)
        container.addView(revealedQuestionsView)
        container.addView(choicesLabel)
        container.addView(choicesContainer)
        container.addView(spacer)
        container.addView(btnRevealDeduction)
        container.addView(btnPrev)
        container.addView(btnNext)
        container.addView(btnAddCase)
        container.addView(btnExportJson)
        container.addView(btnDeleteCustom)
        container.addView(feedbackView)

        scrollView.addView(container)
        setContentView(scrollView)

        renderCase()
    }

    private fun reloadCases() {
        allCases.clear()
        allCases.addAll(baseCases)
        allCases.addAll(loadCustomCases())
    }

    private fun loadCustomCases(): List<DetectiveCase> {
        val raw = prefs.getString("custom_cases_json", "[]") ?: "[]"
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).mapNotNull { idx ->
                val obj = arr.optJSONObject(idx) ?: return@mapNotNull null
                val qArr = obj.optJSONArray("questions") ?: JSONArray()
                val sArr = obj.optJSONArray("suspects") ?: JSONArray()
                DetectiveCase(
                    id = obj.optInt("id", baseCases.size + idx + 1),
                    author = obj.optString("author", "قصة مضافة"),
                    title = obj.optString("title", "قضية بدون عنوان"),
                    story = obj.optString("story", ""),
                    questions = (0 until qArr.length()).map { qArr.optString(it) }.filter { it.isNotBlank() },
                    suspects = (0 until sArr.length()).map { sArr.optString(it) }.filter { it.isNotBlank() },
                    culprit = obj.optString("culprit", ""),
                    hint = obj.optString("hint", "أعد قراءة القصة وركّز على التناقض."),
                    deduction = obj.optString("deduction", ""),
                    isUserAdded = true
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun saveCustomCases(list: List<DetectiveCase>) {
        val arr = JSONArray()
        list.forEach { c ->
            val obj = JSONObject().apply {
                put("id", c.id)
                put("author", c.author)
                put("title", c.title)
                put("story", c.story)
                put("questions", JSONArray(c.questions))
                put("suspects", JSONArray(c.suspects))
                put("culprit", c.culprit)
                put("hint", c.hint)
                put("deduction", c.deduction)
            }
            arr.put(obj)
        }
        prefs.edit().putString("custom_cases_json", arr.toString()).apply()
    }

    private fun showAddCaseDialog() {
        val dialogScroll = ScrollView(this)
        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 24, 32, 24)
        }

        fun makeInput(hintText: String, defaultText: String = "", minLines: Int = 1): EditText {
            return EditText(this).apply {
                hint = hintText
                setText(defaultText)
                this.minLines = minLines
            }
        }

        val etAuthor = makeInput("المؤلف", "شارلوك هولمز")
        val etTitle = makeInput("عنوان القصة")
        val etStory = makeInput("القصة (اذكر المشتبه بهم والخيط داخل النص)", minLines = 4)
        val etQuestions = makeInput("أسئلة استفهام مساعدة (كل سؤال في سطر)", minLines = 2)
        val etSuspects = makeInput("المشتبه بهم (مفصولة بفاصلة ،)")
        val etCulprit = makeInput("المتهم الصحيح")
        val etHint = makeInput("تلميح عند الخطأ", "أعد قراءة القصة وركّز على الخيط.")
        val etDeduction = makeInput("الاستنتاج الكامل", minLines = 2)

        listOf(etAuthor, etTitle, etStory, etQuestions, etSuspects, etCulprit, etHint, etDeduction).forEach {
            form.addView(it)
        }
        dialogScroll.addView(form)

        AlertDialog.Builder(this)
            .setTitle("إضافة قصة جديدة")
            .setView(dialogScroll)
            .setPositiveButton("حفظ") { _, _ ->
                val title = etTitle.text.toString().trim()
                val story = etStory.text.toString().trim()
                val culprit = etCulprit.text.toString().trim()

                if (title.isEmpty() || story.isEmpty() || culprit.isEmpty()) {
                    Toast.makeText(this, "أدخل العنوان والقصة والمتهم الصحيح", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val questions = etQuestions.text.toString()
                    .split("\n")
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .ifEmpty { listOf("؟ ما التناقض الأبرز في القصة؟") }

                val suspects = etSuspects.text.toString()
                    .split(",", "،", "\n")
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .toMutableList()

                if (!suspects.contains(culprit)) suspects.add(culprit)

                val existingCustom = loadCustomCases().toMutableList()
                val nextId = (allCases.maxOfOrNull { it.id } ?: 0) + 1

                existingCustom.add(
                    DetectiveCase(
                        id = nextId,
                        author = etAuthor.text.toString().trim().ifEmpty { "قصة مضافة" },
                        title = title,
                        story = story,
                        questions = questions,
                        suspects = suspects,
                        culprit = culprit,
                        hint = etHint.text.toString().trim().ifEmpty { "أعد قراءة القصة وركّز على الخيط." },
                        deduction = etDeduction.text.toString().trim().ifEmpty { "المتهم هو $culprit." },
                        isUserAdded = true
                    )
                )
                saveCustomCases(existingCustom)
                reloadCases()
                currentIndex = allCases.lastIndex
                renderCase()
                Toast.makeText(this, "تمت إضافة القصة", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }

    private fun deleteCurrentCustomCase() {
        val current = allCases.getOrNull(currentIndex) ?: return
        if (!current.isUserAdded) return

        val updated = loadCustomCases().filterNot {
            it.title == current.title && it.story == current.story
        }
        saveCustomCases(updated)
        reloadCases()
        currentIndex = currentIndex.coerceIn(0, (allCases.size - 1).coerceAtLeast(0))
        renderCase()
        Toast.makeText(this, "تم حذف القصة المضافة", Toast.LENGTH_SHORT).show()
    }

    private fun showJsonBackupDialog() {
        val jsonText = prefs.getString("custom_cases_json", "[]") ?: "[]"
        val tv = EditText(this).apply {
            setText(jsonText)
            minLines = 6
        }
        AlertDialog.Builder(this)
            .setTitle("نسخة JSON للقصص المضافة")
            .setView(tv)
            .setPositiveButton("استيراد") { _, _ ->
                try {
                    JSONArray(tv.text.toString())
                    prefs.edit().putString("custom_cases_json", tv.text.toString()).apply()
                    reloadCases()
                    currentIndex = currentIndex.coerceIn(0, (allCases.size - 1).coerceAtLeast(0))
                    renderCase()
                    Toast.makeText(this, "تم التحديث", Toast.LENGTH_SHORT).show()
                } catch (_: Exception) {
                    Toast.makeText(this, "صيغة JSON غير صالحة", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("إغلاق", null)
            .show()
    }

    private fun refreshProgress() {
        val solved = prefs.getStringSet("solved_ids", emptySet())?.size ?: 0
        progressView.text = "المحلولة: $solved / ${allCases.size}"
    }

    private fun markSolved(id: Int) {
        val set = prefs.getStringSet("solved_ids", emptySet())?.toMutableSet() ?: mutableSetOf()
        set.add(id.toString())
        prefs.edit().putStringSet("solved_ids", set).apply()
        refreshProgress()
    }

    private fun renderCase() {
        if (allCases.isEmpty()) return
        val item = allCases[currentIndex]
        attemptsOnCurrentCase = 0
        btnRevealDeduction.isEnabled = false
        btnRevealDeduction.text = "عرض الاستنتاج الكامل (بعد محاولة واحدة)"
        btnDeleteCustom.visibility = if (item.isUserAdded) View.VISIBLE else View.GONE

        prefs.edit().putInt("last_index", currentIndex).apply()

        headerView.text = "${item.id}. ${item.title} — ${item.author}"
        refreshProgress()
        storyView.text = item.story

        val shownQuestions = mutableListOf<String>()
        revealedQuestionsView.visibility = View.GONE
        revealedQuestionsView.text = ""

        questionsContainer.removeAllViews()
        item.questions.forEachIndexed { idx, q ->
            val qBtn = Button(this).apply {
                text = "؟ سؤال استقصائي ${idx + 1}"
                setOnClickListener {
                    if (!shownQuestions.contains(q)) {
                        shownQuestions.add(q)
                        revealedQuestionsView.text = shownQuestions.joinToString("\n")
                        revealedQuestionsView.visibility = View.VISIBLE
                    }
                }
            }
            questionsContainer.addView(qBtn)
        }

        feedbackView.visibility = View.GONE
        feedbackView.text = ""

        choicesContainer.removeAllViews()
        item.suspects.forEach { person ->
            val btn = Button(this).apply {
                text = person
                setOnClickListener {
                    attemptsOnCurrentCase++
                    btnRevealDeduction.isEnabled = true
                    btnRevealDeduction.text = "عرض الاستنتاج الكامل"

                    if (person == item.culprit) {
                        markSolved(item.id)
                        feedbackView.setTextColor(okColor)
                        feedbackView.text = "إجابة صحيحة!\n${item.deduction}"
                    } else {
                        feedbackView.setTextColor(warnColor)
                        feedbackView.text = "الإجابة غير صحيحة (محاولة $attemptsOnCurrentCase). أعد قراءة القصة!\n${item.hint}"
                    }
                    feedbackView.visibility = View.VISIBLE
                }
            }
            choicesContainer.addView(btn)
        }
    }
}
