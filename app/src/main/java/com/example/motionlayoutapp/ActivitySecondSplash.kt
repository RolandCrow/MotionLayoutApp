package com.example.motionlayoutapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.motionlayoutapp.databinding.ActivitySecondSplashBinding

class ActivitySecondSplash : AppCompatActivity() {
    private lateinit var binding: ActivitySecondSplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondSplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var isTransitionToEnd = false
        binding.buttonAnimate.setOnClickListener {
            if(!isTransitionToEnd) {
                isTransitionToEnd = true
                binding.main.transitionToEnd()
            }  else {
                isTransitionToEnd = false
                binding.main.transitionToStart()
            }
        }
    }
}