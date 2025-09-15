package com.example.ngetest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class Calculator : Fragment() {

    private lateinit var editTextN1: EditText
    private lateinit var editTextN2: EditText
    private lateinit var buttonAdd: Button
    private lateinit var buttonSub: Button
    private lateinit var buttonMul: Button
    private lateinit var buttonDiv: Button
    private lateinit var textView: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_calculator, container, false)

        editTextN1 = view.findViewById(R.id.number1)
        editTextN2 = view.findViewById(R.id.number2)
        buttonAdd = view.findViewById(R.id.btn_add)
        buttonSub = view.findViewById(R.id.btn_sub)
        buttonMul = view.findViewById(R.id.btn_mul)
        buttonDiv = view.findViewById(R.id.btn_div)
        textView = view.findViewById(R.id.answer)

        buttonAdd.setOnClickListener {
            calculate("+")
        }

        buttonSub.setOnClickListener {
            calculate("-")
        }

        buttonMul.setOnClickListener {
            calculate("*")
        }

        buttonDiv.setOnClickListener {
            calculate("/")
        }

        return view
    }

    private fun calculate(op: String) {
        val num1 = editTextN1.text.toString().toDoubleOrNull()
        val num2 = editTextN2.text.toString().toDoubleOrNull()

        if (num1 != null && num2 != null) {
            val result = when (op) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "*" -> num1 * num2
                "/" -> if (num2 != 0.0) num1 / num2 else Double.NaN
                else -> 0.0
            }

            if (result.isNaN()) {
                textView.text = "Tidak bisa bagi 0"
            } else {
                textView.text = result.toString()
                // simpan ke history
                saveToHistory("$num1 $op $num2 = $result")
            }
        }
    }

    private fun saveToHistory(entry: String) {
        historyList.add(entry)
    }

    companion object {
        val historyList = mutableListOf<String>() // List untuk simpan history
    }
}
