package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class QuestionScreen : AppCompatActivity() {
    lateinit var tvQuestion: TextView
    lateinit var tvQuestionCount: TextView
    lateinit var rgOptions: RadioGroup
    lateinit var option1: RadioButton
    lateinit var option2: RadioButton
    lateinit var option3: RadioButton
    lateinit var option4: RadioButton
    lateinit var btnNext: Button

    lateinit var firestore : FirebaseFirestore

    var questionList = ArrayList<QuestionModel>()
    var currentIndex = 0
    var score = 0
    var categoryId = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_question_screen)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvQuestionCount = findViewById(R.id.tvQuestionCount)

        rgOptions = findViewById(R.id.rgOptions)

        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)
        option3 = findViewById(R.id.option3)
        option4 = findViewById(R.id.option4)

        btnNext = findViewById(R.id.btnNext)

        firestore = FirebaseFirestore.getInstance()


        categoryId = intent.getStringExtra("CATEGORY_ID")?: ""

        loadQuestions()

        btnNext.setOnClickListener{
            val selectedId = rgOptions.checkedRadioButtonId
            if(selectedId != -1){

                var selectedOption = ""

                when(selectedId){
                    R.id.option1 -> selectedOption = "A"
                    R.id.option2 -> selectedOption = "B"
                    R.id.option3 -> selectedOption = "C"
                    R.id.option4 -> selectedOption = "D"
                }

                val correctAnswer = questionList[currentIndex].correctAnswer

                if(selectedOption == correctAnswer){
                    score++
                }
                currentIndex++

                if(currentIndex < questionList.size){
                    showQuestion()
                }else{
                    Toast.makeText(this,"Quiz Finished! Score: $score", Toast.LENGTH_LONG).show()
                    val intent = Intent(this,Score::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("TOTAL", questionList.size)
                    intent.putExtra("CATEGORY_ID", categoryId)
                    startActivity(intent)
                    finish()
                }
            }else{
                Toast.makeText(this,"Please select an option",Toast.LENGTH_SHORT).show()
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun loadQuestions(){
        firestore.collection("questions")
            .whereEqualTo("categoryId",categoryId)
            .get()
            .addOnSuccessListener { result ->
                questionList.clear()

                for(doc in result){
                    val question = doc.toObject(QuestionModel::class.java)
                    question.id = doc.id
                    questionList.add(question)
                }
                if(questionList.isNotEmpty()){
                    showQuestion()
                }
            }
    }
    private fun showQuestion(){
        rgOptions.clearCheck()

        val q = questionList[currentIndex]

        tvQuestion.text = q.question
        option1.text = q.optionA
        option2.text = q.optionB
        option3.text = q.optionC
        option4.text = q.optionD

        tvQuestionCount.text =
            "Question ${currentIndex+1} of ${questionList.size}"
    }

}