package com.example.motionlayoutapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motionlayoutapp.databinding.ActivitySplashBinding

class ActivitySplash : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var isTransitionToEnd = false
        binding.buttonAnimate.setOnClickListener {
            if(!isTransitionToEnd) {
                isTransitionToEnd = true
                binding.main.transitionToEnd()
            } else {
                isTransitionToEnd = false
                binding.main.transitionToStart()
            }
        }
    }
}