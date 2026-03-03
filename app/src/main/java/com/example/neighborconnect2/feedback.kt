package com.example.neighborconnect2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.view.View
import android.widget.Button

class feedback : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_feedback)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add click listener to submit button
        val submitButton = findViewById<Button>(R.id.submit_button)
        submitButton.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish()
        }

        // Add click listener to home icon in navigation bar
        val navHome = findViewById<View>(R.id.nav_home)
        val navSearch = findViewById<View>(R.id.nav_search)
        val navTask = findViewById<View>(R.id.nav_task)
        val navUserProfile = findViewById<View>(R.id.nav_userprofile)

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