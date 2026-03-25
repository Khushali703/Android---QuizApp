package com.example.quizmaster

data class QuestionModel (
    var id: String = "",
    var question : String = "",
    var optionA : String = "",
    var optionB : String = "",
    var optionC : String = "",
    var optionD : String = "",
    var correctAnswer : String = "",
    var categoryId : String = "",
    var categoryName : String =""
)