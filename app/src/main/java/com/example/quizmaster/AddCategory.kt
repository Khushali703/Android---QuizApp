package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.core.View

class AddCategory : AppCompatActivity() {

    private lateinit var etCategoryName : EditText
    private lateinit var btnSave : Button
    private lateinit var btnBack : Button
    private lateinit var progressBar: ProgressBar

    private lateinit var db : FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_category)

        etCategoryName = findViewById(R.id.etCategoryName)
        btnSave = findViewById(R.id.btnSaveCategory)
        progressBar = findViewById(R.id.progressBarCategory)
        btnBack = findViewById(R.id.btnBack)

        db = FirebaseFirestore.getInstance()

        btnSave.setOnClickListener{
            saveCategory()
        }
        btnBack.setOnClickListener{
            finish()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun saveCategory(){
        val categoryName = etCategoryName.text.toString().trim()

        if(categoryName.isEmpty()){
            Toast.makeText(this , "please add category",Toast.LENGTH_SHORT).show();
            return
        }

        progressBar.visibility = android.view.View.VISIBLE

        val categoryMap = hashMapOf(
            "name" to categoryName
        )
        db.collection("categories")
            .add(categoryMap)
            .addOnSuccessListener {
                progressBar.visibility = android.view.View.GONE
                Toast.makeText(this,"Category added",Toast.LENGTH_SHORT).show()
                etCategoryName.text.clear()
            }
            .addOnFailureListener {
                progressBar.visibility = android.view.View.GONE
                Toast.makeText(this,"error Adding Category",Toast.LENGTH_SHORT).show()
            }
    }
}