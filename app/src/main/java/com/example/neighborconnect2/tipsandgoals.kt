package com.example.neighborconnect2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View

class tipsandgoals : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tipsandgoals)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add click listeners to navigation bar icons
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