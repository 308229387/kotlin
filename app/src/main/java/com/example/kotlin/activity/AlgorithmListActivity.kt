package com.example.kotlin.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlin.R
import com.example.kotlin.adapter.AlgorithmAdapter
import com.example.kotlin.data.AlgorithmData
import com.example.kotlin.data.HawkConfig
import com.example.kotlin.data.QAItemData
import com.example.kotlin.databinding.ActivityAlgorithmListBinding
import com.orhanobut.hawk.Hawk

/**
 * Author: sym
 * Date: 2021/4/21 7:27 PM
 * Describe:
 */
class AlgorithmListActivity : AppCompatActivity() {
    private lateinit var dataList: ArrayList<QAItemData>
    private lateinit var binding: ActivityAlgorithmListBinding  // 声明Binding对象

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 只通过 Binding 加载布局（删除原有的 setContentView(R.layout.xxx)，避免重复）
        binding = ActivityAlgorithmListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. 初始化 RecyclerView 布局管理器（通过 binding 访问 recyclerView）
        val layoutManager = LinearLayoutManager(this)
        layoutManager.orientation = LinearLayoutManager.VERTICAL
        binding.algorithmRecyclerView.layoutManager = layoutManager  // 已通过Binding调用，无问题

        // 3. Hawk 数据初始化（逻辑不变）
        if (!Hawk.contains(HawkConfig.AlgorithmQA)) {
            Hawk.put(HawkConfig.AlgorithmQA, AlgorithmData.data)
        }
        dataList = Hawk.get(HawkConfig.AlgorithmQA)

        // 4. 初始化适配器（通过 binding 访问 recyclerView，修复原有的直接写id问题）
        val adapter = AlgorithmAdapter(this, dataList)
        binding.algorithmRecyclerView.adapter = adapter  // 关键修复：添加 binding. 前缀
    }
}