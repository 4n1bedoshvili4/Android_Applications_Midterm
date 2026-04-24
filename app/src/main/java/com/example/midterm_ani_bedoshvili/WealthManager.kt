package com.example.midterm_ani_bedoshvili

class WealthManager(private val birthDay: Int) {

    // K = (სახელის ასოების რაოდენობა + გვარის ასოების რაოდენობა) / დაბადების რიცხვი
    //
    private val nameLength = 3
    private val surnameLength = 10
    
    val k: Double = (nameLength + surnameLength).toDouble() / birthDay

    fun calculateFinalSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * k
    }
}
