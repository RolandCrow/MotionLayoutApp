package com.example.motionlayoutapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motionlayoutapp.databinding.ActivityLeftToRightAnimationBinding

class LeftToRightAnimationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLeftToRightAnimationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeftToRightAnimationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var isTransitionToEnd = false
        binding.btnAnimate.setOnClickListener {
            if(!isTransitionToEnd) {
                isTransitionToEnd = true
                binding.motionLayout.transitionToEnd()
            } else {
                isTransitionToEnd = false
                binding.motionLayout.transitionToStart()
            }
        }
    }
}