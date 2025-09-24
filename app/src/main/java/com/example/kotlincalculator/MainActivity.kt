package com.example.kotlincalculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import com.example.kotlincalculator.databinding.ActivityMainBinding
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var lastNumeric = false
    private var stateError = false
    private var lastDot = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setListeners()
    }

    private fun setListeners() {
        val listener = View.OnClickListener { v -> onDigit(v) }
        binding.button0.setOnClickListener(listener)
        binding.button1.setOnClickListener(listener)
        binding.button2.setOnClickListener(listener)
        binding.button3.setOnClickListener(listener)
        binding.button4.setOnClickListener(listener)
        binding.button5.setOnClickListener(listener)
        binding.button6.setOnClickListener(listener)
        binding.button7.setOnClickListener(listener)
        binding.button8.setOnClickListener(listener)
        binding.button9.setOnClickListener(listener)

        val opListener = View.OnClickListener { v -> onOperator(v) }
        binding.buttonAdd.setOnClickListener(opListener)
        binding.buttonSubtract.setOnClickListener(opListener)
        binding.buttonMultiply.setOnClickListener(opListener)
        binding.buttonDivide.setOnClickListener(opListener)

        binding.buttonDot.setOnClickListener { onDecimalPoint() }
        binding.buttonClear.setOnClickListener { onClear() }
        binding.buttonEquals.setOnClickListener { onEqual() }
    }

    private fun onDigit(view: View) {
        if (stateError) {
            binding.resultTextView.text = (view as Button).text
            stateError = false
        } else {
            if (binding.resultTextView.text == "0") {
                binding.resultTextView.text = ""
            }
            binding.resultTextView.append((view as Button).text)
        }
        lastNumeric = true
    }

    private fun onDecimalPoint() {
        if (lastNumeric && !stateError && !lastDot) {
            binding.resultTextView.append(".")
            lastNumeric = false
            lastDot = true
        }
    }

    private fun onOperator(view: View) {
        if (lastNumeric && !stateError) {
            binding.resultTextView.append((view as Button).text)
            lastNumeric = false
            lastDot = false
        }
    }

    private fun onClear() {
        binding.resultTextView.text = "0"
        lastNumeric = false
        stateError = false
        lastDot = false
    }

    private fun onEqual() {
        if (lastNumeric && !stateError) {
            val txt = binding.resultTextView.text.toString()
            val expression = ExpressionBuilder(txt).build()
            try {
                val result = expression.evaluate()
                binding.resultTextView.text = result.toString()
                lastDot = result.toString().contains(".")
            } catch (ex: Exception) {
                binding.resultTextView.text = "Error"
                stateError = true
                lastNumeric = false
            }
        }
    }
}