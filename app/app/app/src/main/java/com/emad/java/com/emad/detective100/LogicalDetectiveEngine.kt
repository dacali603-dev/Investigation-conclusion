package com.emad.detective100

class LogicalDetectiveEngine(private val cases: List<DetectiveCase>) {

    var currentCaseIndex: Int = 0
        private set

    var phase: CasePhase = CasePhase.BRIEFING
        private set

    private val collectedClueIds = mutableSetOf<String>()
    var deductionCorrect: Boolean = false
        private set

    var statusMessage: String = ""
        private set

    val currentCase: DetectiveCase
        get() = cases[currentCaseIndex]

    val collectedClues: List<ClueEntry>
        get() = currentCase.clues.filter { it.id in collectedClueIds }

    val canMoveToDeduction: Boolean
        get() = collectedClueIds.size >= 2

    fun jumpToCase(index: Int, maxUnlockedIndex: Int, unlockAll: Boolean): Boolean {
        if (index !in cases.indices) return false
        if (!unlockAll && index > maxUnlockedIndex) return false
        currentCaseIndex = index
        resetCaseState(CasePhase.BRIEFING)
        return true
    }

    fun startInvestigation() {
        statusMessage = ""
        phase = CasePhase.INVESTIGATING
    }

    fun inspectClue(clueId: String) {
        if (currentCase.clues.any { it.id == clueId }) {
            collectedClueIds.add(clueId)
            statusMessage = ""
        }
    }

    fun moveToDeduction(): Boolean {
        if (!canMoveToDeduction) {
            statusMessage = "اجمع دليلين على الأقل أولًا لتكوين صورة منطقية واضحة."
            return false
        }
        statusMessage = ""
        phase = CasePhase.DEDUCTION
        return true
    }

    fun submitDeduction(optionIndex: Int): Boolean {
        val isCorrect = optionIndex == currentCase.correctDeductionIndex
        deductionCorrect = isCorrect
        return if (isCorrect) {
            statusMessage = "الاستنتاج منطقي وصحيح. الآن اختر المشتبه به المسؤول لتوجيه الاتهام."
            phase = CasePhase.ACCUSATION
            true
        } else {
            statusMessage = "هذا الاستنتاج لا يتوافق مع القرائن المتاحة. راجع الأدلة وأعد المحاولة."
            phase = CasePhase.FAILED
            false
        }
    }

    fun accuseSuspect(suspectName: String): Boolean {
        val suspect = currentCase.suspects.find { it.name == suspectName }
        val isWin = deductionCorrect && (suspect?.isCulprit == true)
        return if (isWin) {
            statusMessage = currentCase.resolutionSummary
            phase = CasePhase.SOLVED
            true
        } else {
            statusMessage = "الاتهام غير مطابق للأدلة أو الاستنتاج. راجع الملابسات وأعد المحاولة."
            phase = CasePhase.FAILED
            false
        }
    }

    fun retryCase() {
        resetCaseState(CasePhase.INVESTIGATING)
    }

    fun goToNextCase(): Boolean {
        if (currentCaseIndex + 1 < cases.size) {
            currentCaseIndex += 1
            resetCaseState(CasePhase.BRIEFING)
            return true
        }
        return false
    }

    private fun resetCaseState(targetPhase: CasePhase) {
        collectedClueIds.clear()
        deductionCorrect = false
        statusMessage = ""
        phase = targetPhase
    }
}
