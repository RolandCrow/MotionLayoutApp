package com.example.motionlayoutapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motionlayoutapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLeftToRight.setOnClickListener {
            val intent = Intent(this@MainActivity, LeftToRightAnimationActivity::class.java)
            startActivity(intent)
        }
        binding.btnCardShuffle.setOnClickListener {
            val intent = Intent(this@MainActivity, CardShuffleActivity::class.java)
            startActivity(intent)
        }
        binding.btnScaleDown.setOnClickListener {
            val intent = Intent(this@MainActivity, ScaleDownAnimationActivity::class.java)
            startActivity(intent)
        }
        binding.btnFaded.setOnClickListener {
            val intent = Intent(this@MainActivity, FadedAnimationActivity::class.java)
            startActivity(intent)
        }
        binding.btnSplash01.setOnClickListener {
            val intent = Intent(this@MainActivity, ActivitySplash::class.java)
            startActivity(intent)
        }
        binding.btnSplash02.setOnClickListener {
            val intent = Intent(this@MainActivity, ActivitySecondSplash::class.java)
            startActivity(intent)
        }
    }
}