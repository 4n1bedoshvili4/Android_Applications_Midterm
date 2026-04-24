package com.example.midterm_ani_bedoshvili

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

class AnalyticsFragment : Fragment(R.layout.fragment_analytics) {

    private val wealthManager = WealthManager(birthDay = 10) //birth day - 10

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResultValue = view.findViewById<TextView>(R.id.ab_li_tv_result_value)

        // მონაცემების მიღება Fragment Result API-თ
        setFragmentResultListener("wealth_data_key") { _, bundle ->
            val income = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")
            
            val result = wealthManager.calculateFinalSavings(income, expenses)
            tvResultValue.text = String.format("%.2f", result)
        }
    }
}
