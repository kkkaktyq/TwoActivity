package com.example.navigation
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textViewWelcome = findViewById<TextView>(R.id.textViewWelcome)
        val userName = intent.getStringExtra("USER_NAME")

        textViewWelcome.text = "Bienvenue, $userName !"
    }
}