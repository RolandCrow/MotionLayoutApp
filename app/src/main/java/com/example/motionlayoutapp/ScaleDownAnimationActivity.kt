package com.example.motionlayoutapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motionlayoutapp.databinding.ActivityScaleDownAnimationBinding

class ScaleDownAnimationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScaleDownAnimationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScaleDownAnimationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var isTransitionToEnd = false
        binding.buttonAnimate.setOnClickListener {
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