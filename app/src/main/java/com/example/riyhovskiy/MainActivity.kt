package com.example.riyhovskiy

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val rollButton: = Button (R.id.button)
        rollButton.setOnClickListener {
            val toast = Toast.makeText( this, "Кубик брошен", Toast.LENGTH_LONG)
            toast.show()
        }
    }
}