package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.TotpSecret
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var name: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var register: Button
    private lateinit var tvLogin : TextView

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()


        db.collection("test")
            .get()
            .addOnSuccessListener { documents ->
                for (document in documents) {
                    val message = document.getString("message")
                    tvMessage.text = message
                }
            }
            .addOnFailureListener {
                tvMessage.text = "Error loading data"
            }

         name = findViewById(R.id.name)
         email = findViewById(R.id.email)
         password = findViewById(R.id.pass)
         register = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.Anlogin)

        register.setOnClickListener {
            registerUser()
        }
        tvLogin.setOnClickListener{
            val Intent = Intent(this , login::class.java)
            startActivity(Intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun registerUser(){
        val name = name.text.toString().trim()
        val email = email.text.toString().trim()
        val password = password.text.toString().trim()
        val pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"

        auth.createUserWithEmailAndPassword(email,password).addOnSuccessListener {
            result ->
                val userId = result.user?.uid
                val userMap = hashMapOf(
                    "name" to name,
                    "email" to email
                )
            if(userId !== null){
                db.collection("users")
                    .document(userId)
                    .set(userMap)
                    .addOnSuccessListener {
                    Toast.makeText(this, "Registration Successful !!", Toast.LENGTH_LONG).show()
                        val screenMain=Intent(this,login::class.java)
                        startActivity(screenMain)
                    }
                    .addOnFailureListener{
                        Toast.makeText(this,"Failed to save data",Toast.LENGTH_LONG).show()
                    }
            }
        }
            .addOnFailureListener { exception -> Toast.makeText(this, exception.message , Toast.LENGTH_LONG).show() }

        if(name.isEmpty() || email.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "please fill all fields...", Toast.LENGTH_LONG).show()
        }else if (!Regex(pattern).matches(email)) {
            Toast.makeText(this, "enter valid email address..", Toast.LENGTH_LONG).show()
        }
    }
}

