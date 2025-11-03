package com.example.kotlin.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlin.R
import com.example.kotlin.databinding.ActivityAlgorithmDetailBinding

/**
 * Author: sym
 * Date: 2021/4/27 3:05 PM
 * Describe:
 */
class AlgorithmDetailActivity : AppCompatActivity() {

    // 1. 声明 Binding 对象
    private lateinit var binding: ActivityAlgorithmDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_algorithm_detail)

        // 2. 用 Binding 加载布局（替换原有的 setContentView）
        binding = ActivityAlgorithmDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent.getIntExtra("image", 0) != null) {
            binding.img.setImageResource(intent.getIntExtra("image", 0))
            binding.img.enable()
        }

    }
}