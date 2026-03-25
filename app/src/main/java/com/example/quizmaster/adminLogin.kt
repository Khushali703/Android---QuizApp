package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class adminLogin : AppCompatActivity() {

    private lateinit var etEmail : EditText
    private lateinit var etPassword : EditText
    private lateinit var btnLogin: Button
    private lateinit var progressBar: ProgressBar

    private lateinit var auth : FirebaseAuth

    private val ADMIN_EMAIL = "khushali@gmail.com"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_login)

        etEmail = findViewById(R.id.etAdminEmail)
        etPassword = findViewById(R.id.etAdminPassword)
        btnLogin = findViewById(R.id.btnAdminLogin)
        progressBar = findViewById(R.id.progressBar)

        auth = FirebaseAuth.getInstance()

        btnLogin.setOnClickListener{
            loginAdmin()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun loginAdmin(){
        val email =  etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if(email.isEmpty() || password.isEmpty()){
            Toast.makeText(this,"Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }
        if(email != ADMIN_EMAIL){
            Toast.makeText(this,"not authorized admin",Toast.LENGTH_SHORT).show()
            return
        }
        progressBar.visibility = View.VISIBLE

        auth.signInWithEmailAndPassword(email,password)
            .addOnSuccessListener {
                progressBar.visibility = View.GONE
                Toast.makeText(this, "admin login success",Toast.LENGTH_SHORT).show()
                val dashboard = Intent(this,AdminDash::class.java)
                startActivity(dashboard)
                finish()
            }
            .addOnFailureListener {
                progressBar.visibility = View.GONE
                Toast.makeText(this , "login Failed",Toast.LENGTH_SHORT).show()
            }
    }
}