package com.emad.detective100

object CasesGenerator100 {

    private val settings = listOf(
        "محطة قطار ليلية", "رصيف ميناء بحري", "مكتبة مخطوطات قديمة",
        "معرض فني", "فندق جبلي", "حلبة سباق", "مختبر أبحاث",
        "سوق تجاري كبير", "استوديو بث", "أرشيف مركزي",
        "مستودع تبريد", "برج اتصالات", "متحف محلي", "ورشة صيانة"
    )

    private val events = listOf(
        "اختفاء طرد فحص مهم", "تلاعب في سجل الوزن والعد", "انتزاع صفحة من دفتر رسمي",
        "تبديل نسخة أصلية بأخرى", "اختفاء مفتاح احتياطي", "خلل متعمد قبل موعد حاسم",
        "تغيير توقيت تسجيل في السجل", "فقدان عينة مخصصة للاختبار", "إدراج بند غير معتمد",
        "تأخير إرسال ملف ضروري"
    )

    private val suspectsA = listOf(
        "نادر", "سامر", "رامي", "فؤاد", "حاتم", "مراد", "سمية", "جمال", "أنس", "وائل"
    )

    private val rolesA = listOf(
        "فني صيانة", "مشرف سجل", "مسؤول أرشيف", "منسق تشغيل", "مراقب مناوبة",
        "فني مختبر", "كاتب قيود", "مهندس نظام", "مشرف حركة", "مدقق ملفات"
    )

    private val suspectsB = listOf(
        "مها", "وليد", "دينا", "نورا", "سهاد", "تامر", "باسل", "مروة", "لمياء", "غادة"
    )

    private val rolesB = listOf(
        "مضيفة خدمة", "عامل تشغيل", "أمينة فهرس", "مسؤولة جرد", "عاملة متابعة",
        "متدرب ميداني", "مساعد باحث", "مشرفة استقبال", "معدة تقارير", "مدققة سجل"
    )

    private val contradictions = listOf(
        "التوقيت المسجل في السجل يناقض ادعاء البقاء في مكان آخر طوال الفترة.",
        "الأداة أو البطاقة المستخدمة ترتبط مباشرة بحساب المشتبه به رغم نفيه.",
        "الشهادة المستقلة والبيانات المسجلة تثبت وجوده في موقع الحدث عكس روايته.",
        "الفرق الزمني بين الإجراء والادعاء يكشف أن روايته غير دقيقة."
    )

    fun generateAll(count: Int = 100): List<DetectiveCase> {
        return (1..count).map { num ->
            val idx = num - 1
            val setting = settings[idx % settings.size]
            val event = events[(idx * 3) % events.size]
            val culpritName = suspectsA[idx % suspectsA.size]
            val culpritRole = rolesA[idx % rolesA.size]
            val innocentName = suspectsB[(idx * 2) % suspectsB.size]
            val innocentRole = rolesB[(idx * 2) % rolesB.size]
            val contradictionText = contradictions[idx % contradictions.size]

            val prevContext = if (num > 1) {
                "امتدادًا لخيط القضية #${num - 1}، انتقل التحقيق إلى ($setting) حيث وقع ($event)."
            } else {
                "بداية الملف رقم #1 في ($setting) إثر بلاغ عن ($event)."
            }

            val narrative = """
                $prevContext
                يقول ($culpritName - $culpritRole): "لم أتدخل في هذا الأمر وبقيت في مهامي المعتادة طوال الوقت".
                يقول ($innocentName - $innocentRole): "كنت أتابع عملي المحدد ولم أقترب من موضع الخلل".
            """.trimIndent()

            val clues = listOf(
                ClueEntry(
                    id = "c${num}_1",
                    title = "سجل الحركة والتوقيت",
                    detail = "السجل يوضح تحركًا مرتبطًا بـ ($culpritName) في توقيت يتعارض مع روايته حول ($event)."
                ),
                ClueEntry(
                    id = "c${num}_2",
                    title = "أثر مادي أو قيد إداري",
                    detail = "فحص التفاصيل في ($setting) أظهر أثرًا يرتبط ببطاقة أو أداة تخص ($culpritName)."
                ),
                ClueEntry(
                    id = "c${num}_3",
                    title = "مطابقة موقف ($innocentName)",
                    detail = "البيانات المتاحة تدعم أن ($innocentName - $innocentRole) كان في موقعه المقرر ولا يوجد دليل ضده."
                )
            )

            val options = listOf(
                "$contradictionText لذلك فالأدلة ترجّح مسؤولية ($culpritName).",
                "($innocentName) هو المسؤول لمجرد وجوده في المبنى خلال الدوام.",
                "الواقعة حدثت تلقائيًا دون أي تدخل أو تناقض في الأقوال."
            )

            val leadText = if (num < count) {
                "هذا الخيط يفتح القضية #${num + 1}"
            } else {
                "تم إغلاق جميع القضايا الـ $count بنجاح"
            }

            DetectiveCase(
                number = num,
                title = "القضية #$num: $event في $setting",
                setting = "$setting — ملف #$num",
                narrative = narrative,
                suspects = listOf(
                    SuspectProfile(
                        name = culpritName,
                        role = culpritRole,
                        alibiStatement = "يدعي الالتزام بمهامه وعدم التدخل في ($event).",
                        isCulprit = true
                    ),
                    SuspectProfile(
                        name = innocentName,
                        role = innocentRole,
                        alibiStatement = "يؤكد بقاءه في نطاق عمله ($innocentRole).",
                        isCulprit = false
                    )
                ),
                clues = clues,
                deductionPrompt = "ما الاستنتاج المنطقي الصحيح في القضية #$num؟",
                deductionOptions = options,
                correctDeductionIndex = 0,
                resolutionSummary = "تم حل القضية #$num منطقيًا، واتضح أن ($culpritName) هو المسؤول عن ($event). $leadText.",
                nextCaseLead = leadText
            )
        }
    }
}
