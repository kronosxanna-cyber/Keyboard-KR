package com.example.keyboardkr

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class MyKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {
        val keyboardView = layoutInflater.inflate(R.layout.keyboard_view, null) as LinearLayout

        val btnA = keyboardView.findViewById<Button>(R.id.btn_a)
        val btnB = keyboardView.findViewById<Button>(R.id.btn_b)
        val btnSpace = keyboardView.findViewById<Button>(R.id.btn_space)
        val btnDel = keyboardView.findViewById<Button>(R.id.btn_del)

        btnA.setOnClickListener { currentInputConnection?.commitText("А", 1) }
        btnB.setOnClickListener { currentInputConnection?.commitText("Б", 1) }
        btnSpace.setOnClickListener { currentInputConnection?.commitText(" ", 1) }
        btnDel.setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        return keyboardView
    }
}
