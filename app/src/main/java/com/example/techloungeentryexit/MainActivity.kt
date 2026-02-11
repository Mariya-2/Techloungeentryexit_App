package com.example.techloungeentryexit

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById<TextView>(R.id.tvCounter)
        val btnCheckIn = findViewById<Button>(R.id.btnCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btnCheckOut)

        btnCheckIn.setOnClickListener {
            counter++
            tvCounter.text = counter.toString()
            Toast.makeText(this, "Checked In", Toast.LENGTH_SHORT).show()
        }

        btnCheckOut.setOnClickListener {
            if (counter > 0) {
                counter--
                tvCounter.text = counter.toString()
                Toast.makeText(this, "Checked Out", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No one to Check Out", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
