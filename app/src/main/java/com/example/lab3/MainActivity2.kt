package com.example.lab3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.View
import android.widget.Button
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {

    private var lastSelectedButton: Button? = null
    private var originalBackgroundDrawable: Drawable? = null
    private var originalBackgroundTint: ColorStateList? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val button10 = findViewById<Button>(R.id.button10)
        val button11 = findViewById<Button>(R.id.button11)
        val button12 = findViewById<Button>(R.id.button12)
        val button13 = findViewById<Button>(R.id.button13)
        val textViewError = findViewById<TextView>(R.id.textView5)

        button10.setOnClickListener {
            handleIncorrectAnswer(it as Button, textViewError)
        }

        button11.setOnClickListener {
            handleIncorrectAnswer(it as Button, textViewError)
        }

        button12.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }

        button13.setOnClickListener {
            handleIncorrectAnswer(it as Button, textViewError)
        }
    }
    private fun handleIncorrectAnswer(button: Button, errorMessage: TextView) {
        if (lastSelectedButton != null && originalBackgroundDrawable != null) {
            lastSelectedButton!!.background = originalBackgroundDrawable
            lastSelectedButton!!.backgroundTintList = originalBackgroundTint
        }

        lastSelectedButton = button
        originalBackgroundDrawable = button.background
        originalBackgroundTint = button.backgroundTintList

        button.backgroundTintList = ColorStateList.valueOf(Color.RED)

        errorMessage.visibility = View.VISIBLE
    }
}