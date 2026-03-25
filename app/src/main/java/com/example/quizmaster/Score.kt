package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.animation.ObjectAnimator
import android.widget.ProgressBar

class Score : AppCompatActivity() {

    lateinit var tvScore: TextView
    lateinit var tvTotal: TextView
    lateinit var tvMessage: TextView

    lateinit var btnRetry: Button
    lateinit var btnHome: Button
    lateinit var scoreProgress : ProgressBar

    var score = 0
    var total = 0
    var categoryId = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score)

        tvScore = findViewById(R.id.tvScore)
        tvTotal = findViewById(R.id.tvTotal)
        tvMessage = findViewById(R.id.tvMessage)
        scoreProgress = findViewById(R.id.scoreProgress)
        btnRetry = findViewById(R.id.btnRetry)
        btnHome = findViewById(R.id.btnHome)

        score = intent.getIntExtra("SCORE",0)
        total = intent.getIntExtra("TOTAL",0)
        categoryId = intent.getStringExtra("CATEGORY_ID")?: ""

        showResult()

        btnRetry.setOnClickListener {

            val intent = Intent(this, QuestionScreen::class.java)
            intent.putExtra("CATEGORY_ID", categoryId)
            startActivity(intent)
            finish()
        }
        btnHome.setOnClickListener {

            val intent = Intent(this, categories::class.java)
            startActivity(intent)
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun showResult(){

        tvScore.text = "$score / $total"
        tvTotal.text = "Total Questions: $total"

        val percentage = if(total > 0) (score * 100) / total else 0

        animateProgress(percentage)

        when{
            percentage >= 80 -> tvMessage.text = "Excellent!"
            percentage >= 50 -> tvMessage.text = "Good Job!"
            percentage >= 30 -> tvMessage.text = "Keep Practicing!"
            else -> tvMessage.text = "Try Again!"
        }
    }
    private fun animateProgress(progressValue: Int){

        val animator = ObjectAnimator.ofInt(scoreProgress, "progress", 0, progressValue)
        animator.duration = 1500
        animator.start()
    }
}