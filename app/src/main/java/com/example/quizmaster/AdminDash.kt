package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class AdminDash : AppCompatActivity() {

    private lateinit var btnAddCategory: Button
    private lateinit var btnAddQuestion: Button
    private lateinit var btnViewQuestion: Button
    private lateinit var btnLogout : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_dash)

        btnAddCategory = findViewById(R.id.btnAddCategory)
        btnAddQuestion = findViewById(R.id.btnAddQuestion)
        btnViewQuestion = findViewById(R.id.btnViewQuestions)
        btnLogout = findViewById(R.id.btnLogout)
        
        btnAddCategory.setOnClickListener{
            val addCategory = Intent(this,AddCategory::class.java)
            startActivity(addCategory)
        }
        btnAddQuestion.setOnClickListener{
            val addQuestion = Intent(this,AddQuestion::class.java)
            startActivity(addQuestion)
        }
        btnViewQuestion.setOnClickListener{
            val viewQuestion = Intent(this, ViewQuestion::class.java)
            startActivity(viewQuestion)
        }
        btnLogout.setOnClickListener{
            FirebaseAuth.getInstance().signOut()
            finish()
            val logout = Intent(this,adminLogin::class.java)
            startActivity(logout)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}