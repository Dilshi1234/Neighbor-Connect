package com.example.neighborconnect2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.TextView
import android.view.View

class skillsharing : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_skillsharing)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add click listener to the "View Profile" text in Home & Maintenance section
        val viewProfileText = findViewById<TextView>(R.id.view_profile_maintenance)
        viewProfileText.setOnClickListener {
            val intent = Intent(this, supplierprofile::class.java)
            startActivity(intent)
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