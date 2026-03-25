package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class login : AppCompatActivity() {

    private lateinit var email : EditText
    private lateinit var password : EditText
    private lateinit var login : Button

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        email = findViewById(R.id.email)
        password = findViewById(R.id.pass)
        login = findViewById(R.id.btnReg)

       auth = FirebaseAuth.getInstance()

        login.setOnClickListener() {
            loginUser()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    private fun loginUser(){
       val email = email.text.toString().trim();
        val password = password.text.toString().trim();

        if(email.isEmpty() || password.isEmpty()){
            Toast.makeText(this,"please fill all fields !", Toast.LENGTH_SHORT).show()
        }
        auth.signInWithEmailAndPassword(email,password)
            .addOnSuccessListener {
                Toast.makeText(this,"login successful", Toast.LENGTH_SHORT).show()

                val startQuiz = Intent(this,categories::class.java)
                startActivity(startQuiz)
                finish()
            }
            .addOnFailureListener {
                exception ->
                Toast.makeText(this , exception.message,Toast.LENGTH_SHORT).show()
            }
    }
}