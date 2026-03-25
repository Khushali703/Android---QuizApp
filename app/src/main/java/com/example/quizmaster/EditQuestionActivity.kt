package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class EditQuestionActivity : AppCompatActivity() {

    private lateinit var etQuestion : EditText
    private lateinit var etOptionA : EditText
    private lateinit var etOptionB: EditText
    private lateinit var etOptionC: EditText
    private lateinit var etOptionD: EditText
    private lateinit var btnUpdate : Button
    private lateinit var spinnerCorrect : Spinner
    private lateinit var progressBar : ProgressBar
    private lateinit var btnBack : Button

    private lateinit var db : FirebaseFirestore
    private lateinit var docId : String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_question)

    db = FirebaseFirestore.getInstance()

        etQuestion = findViewById(R.id.etQuestion)
        etOptionA = findViewById(R.id.etOptionA)
        etOptionB = findViewById(R.id.etOptionB)
        etOptionC = findViewById(R.id.etOptionC)
        etOptionD = findViewById(R.id.etOptionD)
        spinnerCorrect = findViewById(R.id.spCorrectAnswer)
        btnUpdate = findViewById(R.id.btnUpdate)
        progressBar = findViewById(R.id.progressBar)
        btnBack = findViewById(R.id.btnBack)

        docId = intent.getStringExtra("docId") ?: ""

        setupSpinner()
        loadQuestion()

        btnUpdate.setOnClickListener{
            updateQuestion()
        }
        btnBack.setOnClickListener{
            val Intent = Intent(this,ViewQuestion::class.java)
            startActivity(Intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun setupSpinner(){
        val options = arrayOf("A", "B", "c", "D")
        val adapter = ArrayAdapter(this , android.R.layout.simple_spinner_item, options)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_item)
        spinnerCorrect.adapter = adapter
    }
    private fun loadQuestion(){
        progressBar.visibility = ProgressBar.VISIBLE

        db.collection("questions").document(docId).get()
            .addOnSuccessListener { document ->
                if(document != null){
                    etQuestion.setText(document.getString("question"))
                    etOptionA.setText(document.getString("optionB"))
                    etOptionC.setText(document.getString("optionC"))
                    etOptionD.setText(document.getString("optionD"))

                    val correct = document.getString("correctAnswer")
                    val position = (spinnerCorrect.adapter as ArrayAdapter<String>).getPosition(correct)
                    spinnerCorrect.setSelection(position)

                }
                progressBar.visibility = ProgressBar.GONE
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load question", Toast.LENGTH_SHORT).show()
                progressBar.visibility = ProgressBar.GONE
            }
    }
    private fun updateQuestion() {
        val question = etQuestion.text.toString()
        val optionA = etOptionA.text.toString()
        val optionB = etOptionB.text.toString()
        val optionC = etOptionC.text.toString()
        val optionD = etOptionD.text.toString()
        val correct = spinnerCorrect.selectedItem.toString()

        if (question.isEmpty() || optionA.isEmpty() || optionB.isEmpty() ||
            optionC.isEmpty() || optionD.isEmpty()) {

            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }
        progressBar.visibility = ProgressBar.VISIBLE

        val updatedData = hashMapOf(
            "question" to question,
            "optionA" to optionA,
            "optionB" to optionB,
            "optionC" to optionC,
            "optionD" to optionD,
            "correctAnswer" to correct
        )

        db.collection("questions").document(docId)
            .update(updatedData as Map<String, Any>)
            .addOnSuccessListener {
                Toast.makeText(this, "Question Updated", Toast.LENGTH_SHORT).show()
                progressBar.visibility = ProgressBar.GONE
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Update Failed", Toast.LENGTH_SHORT).show()
                progressBar.visibility = ProgressBar.GONE
            }
    }
}