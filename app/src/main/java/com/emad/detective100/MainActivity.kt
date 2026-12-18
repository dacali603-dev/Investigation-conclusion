package com.emad.detective100

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentIndex = 0
    private val cases: List<DetectiveCase> by lazy { CasesGenerator100.generateCases() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scrollView = ScrollView(this)
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 48, 40, 48)
        }

        val titleView = TextView(this).apply {
            textSize = 22f
            setPadding(0, 0, 0, 16)
        }

        val storyView = TextView(this).apply {
            textSize = 16f
            setPadding(0, 0, 0, 24)
        }

        val solutionView = TextView(this).apply {
            textSize = 15f
            setPadding(0, 16, 0, 24)
        }

        val btnShowSolution = Button(this).apply {
            text = "إظهار الاستنتاج"
        }

        val btnNextCase = Button(this).apply {
            text = "القضية التالية"
        }

        fun renderCase() {
            val item = cases[currentIndex]
            titleView.text = "قضية ${item.id}: ${item.title}"
            storyView.text = "${item.summary}\n\nالأدلة:\n- ${item.clues.joinToString("\n- ")}"
            solutionView.text = ""
        }

        btnShowSolution.setOnClickListener {
            val item = cases[currentIndex]
            val analysis = LogicalDetectiveEngine.analyzeCase(item)
            solutionView.text = "المشتبه به: ${item.suspect}\nالتحليل: $analysis"
        }

        btnNextCase.setOnClickListener {
            currentIndex = (currentIndex + 1) % cases.size
            renderCase()
        }

        container.addView(titleView)
        container.addView(storyView)
        container.addView(btnShowSolution)
        container.addView(btnNextCase)
        container.addView(solutionView)

        scrollView.addView(container)
        setContentView(scrollView)

        renderCase()
    }
}
