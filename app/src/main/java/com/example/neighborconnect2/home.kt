package com.example.neighborconnect2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View

class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val boxRegistration: View = findViewById(R.id.box_registration)
        boxRegistration.setOnClickListener {
            val intent = Intent(this, Registration::class.java)
            startActivity(intent)
        }

        val boxNeighbors: View = findViewById(R.id.box_neighbors)
        boxNeighbors.setOnClickListener {
            val intent = Intent(this, skillsharing::class.java)
            startActivity(intent)
        }

        val boxFeed: View = findViewById(R.id.box_feed)
        boxFeed.setOnClickListener {
            val intent = Intent(this, feedback::class.java)
            startActivity(intent)
        }

        val boxNotifications: View = findViewById(R.id.box_notifications)
        boxNotifications.setOnClickListener {
            val intent = Intent(this, Notification::class.java)
            startActivity(intent)
        }

        val boxChat: View = findViewById(R.id.box_chat)
        boxChat.setOnClickListener {
            val intent = Intent(this, livechat::class.java)
            startActivity(intent)
        }

        val boxGoals: View = findViewById(R.id.box_goals)
        boxGoals.setOnClickListener {
            val intent = Intent(this, tipsandgoals::class.java)
            startActivity(intent)
        }

        // Add click listener to home icon in navigation bar
        val navHome: View = findViewById(R.id.nav_home)
        val navSearch: View = findViewById(R.id.nav_search)
        val navTask: View = findViewById(R.id.nav_task)
        val navUserProfile: View = findViewById(R.id.nav_userprofile)

        navHome.setOnClickListener {
            // Already on home screen, so just stay here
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