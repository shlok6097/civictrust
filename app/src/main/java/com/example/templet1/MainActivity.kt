package com.example.templet1

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val profileIcon: ImageView = findViewById(R.id.profileIcon)

        profileIcon.setOnClickListener {
            val profileFragment = Profile()

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, profileFragment)
                .addToBackStack(null) // allows going back
                .commit()
        }

        val notificationIcon: ImageView = findViewById(R.id.notificationBell)
        notificationIcon.setOnClickListener {
            val notificationFragment = Notification()

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, notificationFragment)
                .addToBackStack(null) // allows going back
                .commit()
        }


        }
    }