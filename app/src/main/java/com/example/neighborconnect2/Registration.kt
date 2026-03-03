package com.example.neighborconnect2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.view.View

class Registration : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)

        val submitButton: Button = findViewById(R.id.submit_button)
        submitButton.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish()
        }

        // Add click listener to home icon in navigation bar
        val navHome: View = findViewById(R.id.nav_home)
        val navSearch: View = findViewById(R.id.nav_search)
        val navTask: View = findViewById(R.id.nav_task)
        val navUserProfile: View = findViewById(R.id.nav_userprofile)

        navHome.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish()
        }

        navSearch.setOnClickListener {
            val intent = Intent(this, search::class.java)
            startActivity(intent)
            finish()
        }

        navTask.setOnClickListener {
            val intent = Intent(this, taskupdate::class.java)
            startActivity(intent)
            finish()
        }

        navUserProfile.setOnClickListener {
            val intent = Intent(this, userprofile::class.java)
            startActivity(intent)
            finish()
        }
    }
}