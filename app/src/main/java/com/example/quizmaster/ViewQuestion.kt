package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class ViewQuestion : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar : ProgressBar
    private lateinit var questionList : MutableList<QuestionModel>
    private lateinit var adapter : QuestionAdapter
    private lateinit var btnBack : Button

    private lateinit var db:FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_question)

        recyclerView = findViewById(R.id.recyclerViewQuestions)
        progressBar = findViewById(R.id.progressBarView)
        btnBack = findViewById(R.id.btnBack)

        recyclerView.layoutManager = LinearLayoutManager(this)

        questionList = mutableListOf()
        adapter = QuestionAdapter(this, questionList)
        recyclerView.adapter = adapter

        db = FirebaseFirestore.getInstance()

        loadQuestions()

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
    private fun loadQuestions() {

        progressBar.visibility = View.VISIBLE

        db.collection("questions")
            .get()
            .addOnSuccessListener { result ->

                questionList.clear()

                for (document in result) {

                    val question = document.toObject(QuestionModel::class.java)
                    question.id = document.id
                    questionList.add(question)
                }

                adapter.notifyDataSetChanged()
                progressBar.visibility = View.GONE
            }
    }
}