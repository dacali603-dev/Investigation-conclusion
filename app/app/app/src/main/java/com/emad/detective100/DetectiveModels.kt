package com.emad.detective100

/**
 * يمثل دليلاً أو قرينة واحدة داخل القضية
 */
data class ClueEntry(
    val id: String,
    val title: String,
    val detail: String
)

/**
 * يمثل مشتبهاً به واحداً مع روايته/إفادته
 */
data class SuspectProfile(
    val name: String,
    val role: String,
    val alibiStatement: String,
    val isCulprit: Boolean
)

/**
 * النموذج الكامل للقضية المنطقية
 */
data class DetectiveCase(
    val number: Int,
    val title: String,
    val setting: String,
    val narrative: String,
    val suspects: List<SuspectProfile>,
    val clues: List<ClueEntry>,
    val deductionPrompt: String,
    val deductionOptions: List<String>,
    val correctDeductionIndex: Int,
    val resolutionSummary: String,
    val nextCaseLead: String
)

/**
 * مراحل سير التحقيق داخل كل قضية
 */
enum class CasePhase {
    BRIEFING,       // قراءة القصة والمشتبه بهم
    INVESTIGATING,  // جمع الأدلة (دليلين على الأقل)
    DEDUCTION,      // اختيار الاستنتاج المنطقي الصحيح
    ACCUSATION,     // توجيه الاتهام للمشتبه به
    SOLVED,         // حل القضية بنجاح
    FAILED          // استنتاج أو اتهام خاطئ
}
