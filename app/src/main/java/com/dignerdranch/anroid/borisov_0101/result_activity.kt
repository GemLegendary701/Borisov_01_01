package com.dignerdranch.anroid.borisov_0101

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result_activity)
        val FinalResult: TextView = findViewById(R.id.tvFinalResult)
        val result = intent.getDoubleExtra("result", 0.0)
        FinalResult.text = String.format("%.6f", result)
    }
}