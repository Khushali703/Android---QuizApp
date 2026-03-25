package com.example.quizmaster

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class categories : AppCompatActivity() {
    lateinit var firestore: FirebaseFirestore
    lateinit var gk: CardView
    lateinit var sci: CardView
    lateinit var math: CardView
    lateinit var comp: CardView
    lateinit var programming: CardView
    lateinit var sports: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_categories)

         gk = findViewById(R.id.gk)
        sci = findViewById(R.id.sci)
        math = findViewById(R.id.math)
        comp = findViewById(R.id.comp)
         programming = findViewById(R.id.programming)
        sports = findViewById(R.id.sports)

         firestore = FirebaseFirestore.getInstance()

        fetchCategories()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun fetchCategories(){
        firestore.collection("categories")
            .get()
            .addOnSuccessListener {
                documents ->
                for(doc in documents){
                    val name = doc.getString("name")
                    val id = doc.id


                        when (name) {
                            "General Knowledge" -> gk.setOnClickListener { openQuiz(name) }

                            "Science" -> sci.setOnClickListener { openQuiz(name) }

                            "Maths" -> math.setOnClickListener { openQuiz(name) }

                            "Computer" -> comp.setOnClickListener { openQuiz(name) }

                            "Programming" -> programming.setOnClickListener { openQuiz(name) }

                            "Sports & Entertainment" -> sports.setOnClickListener { openQuiz(name) }
                        }

                }
            }
    }
    fun openQuiz(categoryId: String){
        Toast.makeText(this,"Category ID: $categoryId", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, QuestionScreen::class.java)
        intent.putExtra("CATEGORY_ID", categoryId)
        startActivity(intent)

    }

}