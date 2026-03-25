package com.example.quizmaster

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore


class QuestionAdapter(
    private val context : Context,
    private val questionList : MutableList<QuestionModel>
) : RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder>() {

    private val db = FirebaseFirestore.getInstance()

    class QuestionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvQuestion: TextView = itemView.findViewById(R.id.tvQuestion)
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_question, parent, false)
        return QuestionViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuestionViewHolder, position: Int) {
        val question = questionList[position]

        holder.tvQuestion.text = question.question
        holder.tvCategory.text = "Category : ${question.categoryName}"

        holder.btnDelete.setOnClickListener{
            db.collection("questions")
                .document(question.id)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(context,"Deleted",Toast.LENGTH_SHORT).show()
                    questionList.removeAt(position)
                    notifyDataSetChanged()
                }
        }
        holder.btnEdit.setOnClickListener {
            val intent = Intent(context, EditQuestionActivity::class.java)
            intent.putExtra("docId", questionList[position].id)
            context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
       return questionList.size
    }

}

