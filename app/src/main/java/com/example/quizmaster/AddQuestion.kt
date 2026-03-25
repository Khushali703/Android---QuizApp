package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class AddQuestion : AppCompatActivity() {

    private lateinit var spinnerCategory : Spinner
    private lateinit var etQuestion : EditText
    private lateinit var etOptionA: EditText
    private lateinit var etOptionB: EditText
    private lateinit var etOptionC: EditText
    private lateinit var etOptionD: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnSave: Button
    private lateinit var btnBack : Button
    private lateinit var progressBar: ProgressBar

    private lateinit var db : FirebaseFirestore

    private val categoryList = mutableListOf<String>()
    private val categoryIdList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_question)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        etQuestion = findViewById(R.id.etQuestion)
        etOptionA = findViewById(R.id.etOptionA)
        etOptionB = findViewById(R.id.etOptionB)
        etOptionC = findViewById(R.id.etOptionC)
        etOptionD = findViewById(R.id.etOptionD)
        radioGroup = findViewById(R.id.radioGroup)
        btnSave = findViewById(R.id.btnSaveQuestion)
        progressBar = findViewById(R.id.progressBarQuestion)
        btnBack = findViewById(R.id.btnBack)

        db = FirebaseFirestore.getInstance()

        loadCategories()

        btnSave.setOnClickListener{
            saveQuestion()
        }
        btnBack.setOnClickListener{
            val Intent = Intent(this,AdminDash::class.java)
            startActivity(Intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun loadCategories(){
        db.collection("categories")
            .get()
            .addOnSuccessListener { result ->
                categoryList.clear()
                categoryIdList.clear()

                for (document in result){
                   val name = document.getString("name")
                   if (name != null){
                      categoryList.add(name)
                      categoryIdList.add(document.id)
                   }
                }
                val adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_spinner_item,
                    categoryList
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_item)
                spinnerCategory.adapter=adapter
            }
            .addOnFailureListener {
                Toast.makeText(this,"failed to load categories",Toast.LENGTH_SHORT).show()
            }
    }
    private fun saveQuestion(){
        val question = etQuestion.text.toString().trim()
        val optionA = etOptionA.text.toString().trim()
        val optionB = etOptionB.text.toString().trim()
        val optionC = etOptionC.text.toString().trim()
        val optionD = etOptionD.text.toString().trim()

        if (question.isEmpty() || optionA.isEmpty() || optionB.isEmpty()
            || optionC.isEmpty() || optionD.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }
        val selectedTd = radioGroup.checkedRadioButtonId

        if(selectedTd == -1){
            Toast.makeText(this,"select correct answer",Toast.LENGTH_SHORT).show()
            return
        }
        val correctAnswer = when(selectedTd){
            R.id.rbA -> "A"
            R.id.rbB -> "B"
            R.id.rbC -> "C"
            R.id.rbD -> "D"
            else -> ""
        }
        progressBar.visibility = View.VISIBLE

        val selectedPosition = spinnerCategory.selectedItemPosition
        val categoryName = categoryList[selectedPosition]
        val categoryId = categoryList[selectedPosition]

        val questionMap = hashMapOf(
            "question" to question,
            "optionA" to optionA,
            "optionB" to optionB,
            "optionC" to optionC,
            "optionD" to optionD,
            "correctAnswer" to correctAnswer,
            "categoryId" to categoryId,
            "categoryName" to categoryName
        )
        db.collection("questions")
            .add(questionMap)
            .addOnSuccessListener {
                progressBar.visibility = View.GONE
                Toast.makeText(this,"Question Added !",Toast.LENGTH_SHORT).show()
                clearFields()
            }
            .addOnFailureListener {
                progressBar.visibility = View.GONE
                Toast.makeText(this, "Failed to add question", Toast.LENGTH_SHORT).show()
            }
    }
    private fun clearFields() {
        etQuestion.text.clear()
        etOptionA.text.clear()
        etOptionB.text.clear()
        etOptionC.text.clear()
        etOptionD.text.clear()
        radioGroup.clearCheck()
    }

}