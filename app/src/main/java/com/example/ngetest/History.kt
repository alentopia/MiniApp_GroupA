package com.example.ngetest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class HistoryFragment : Fragment() {

    private lateinit var historyView: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_history, container, false)

        historyView = view.findViewById(R.id.historyView)

        val sb = StringBuilder()
        for (h in Calculator.historyList) {
            sb.append(h).append("\n")
        }

        historyView.text = if (sb.isEmpty()) "Belum ada history" else sb.toString()

        return view
    }
}
