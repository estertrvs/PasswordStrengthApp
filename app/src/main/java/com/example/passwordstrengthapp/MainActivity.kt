package com.example.passwordstrengthapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import android.view.View

class MainActivity : AppCompatActivity() {

    private lateinit var inputPassword: EditText
    private lateinit var strengthBar: View
    private lateinit var strengthDescription: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputPassword = findViewById(R.id.inputPassword)
        strengthBar = findViewById(R.id.strengthBar)
        strengthDescription = findViewById(R.id.strengthDescription)

        inputPassword.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                evaluatePassword(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun evaluatePassword(password: String) {

        var score = 0

        if (password.length >= 8) score++
        if (password.any { it.isDigit() }) score++
        if (password.any { it.isUpperCase() }) score++
        if (password.any { !it.isLetterOrDigit() }) score++

        when (score) {
            0 -> updateUI("#CCCCCC", "Muito fraca")
            1 -> updateUI("#FF6B6B", "Fraca")
            2 -> updateUI("#F7B731", "Média")
            3 -> updateUI("#20BF6B", "Forte")
            4 -> updateUI("#0FB9B1", "Muito forte")
        }
    }

    private fun updateUI(color: String, description: String) {
        strengthBar.setBackgroundColor(android.graphics.Color.parseColor(color))
        strengthDescription.text = description
    }
}
