package com.example.motionlayoutapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motionlayoutapp.databinding.ActivityCardShuffleBinding

class CardShuffleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCardShuffleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCardShuffleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textRegister.setOnClickListener {
            binding.motionLayout.transitionToEnd()
        }

        binding.textLogin.setOnClickListener {
            binding.motionLayout.transitionToStart()
        }

    }
}