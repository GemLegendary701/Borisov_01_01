package com.dignerdranch.anroid.borisov_0101

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
class SecondActivity : AppCompatActivity() {

    private lateinit var etInputNumber: EditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var tvResult: TextView
    private lateinit var btnEnter: androidx.appcompat.widget.AppCompatButton
    private val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")
    private var calculationResult = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)

        initViews()
        setupSpinners()
        setupCalculateButton()
    }

    private fun initViews() {
        etInputNumber = findViewById(R.id.etInputNumber)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        tvResult = findViewById(R.id.tvResult)
        btnEnter = findViewById(R.id.btnEnter)
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        spinnerFrom.setSelection(0)
        spinnerTo.setSelection(1)
    }

    private fun setupCalculateButton() {
        btnEnter.setOnClickListener {
            calculateConversion()
        }
    }

    private fun calculateConversion() {
        val inputText = etInputNumber.text.toString()

        if (inputText.isEmpty()) {
            showToast("Введите число")
            return
        }

        try {
            val inputValue = inputText.toDouble()
            val fromUnit = spinnerFrom.selectedItemPosition
            val toUnit = spinnerTo.selectedItemPosition

            val result = convertData(inputValue, fromUnit, toUnit)
            calculationResult  = result
            tvResult.text = String.format("%.6f", result)
            startAuto()
        } catch (e: NumberFormatException) {
            showToast("Некорректное число")
        }
    }
    private fun startAuto(){
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("result", calculationResult)
            startActivity(intent)
        }, 5000)
    }

    private fun convertData(value: Double, fromUnit: Int, toUnit: Int): Double {
        val bytes = when (fromUnit) {
            0 -> value
            1 -> value * 1024
            2 -> value * 1024 * 1024
            3 -> value * 1024 * 1024 * 1024
            else -> value
        }

        return when (toUnit) {
            0 -> bytes
            1 -> bytes / 1024
            2 -> bytes / (1024 * 1024)
            3 -> bytes / (1024 * 1024 * 1024)
            else -> bytes
        }
    }
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}