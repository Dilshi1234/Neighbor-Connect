package com.example.neighborconnect2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launch)

        // Find the button by its ID
        val getStartedButton: Button = findViewById(R.id.get_started_button)

        // Set an onClickListener for the button
        getStartedButton.setOnClickListener {
            // Use Intent to navigate to the next screen.
            // Replace NextActivity::class.java with the name of your next screen's Activity.
            val intent = Intent(this, OnboardScreenOneActivity::class.java)
            startActivity(intent)
        }
    }
}
