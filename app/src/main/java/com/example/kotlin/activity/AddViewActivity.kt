package com.example.kotlin.activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.RelativeLayout
import android.widget.Toast
import com.example.kotlin.R
import com.example.kotlin.base.BaseActivity
import com.example.kotlin.databinding.ActivityAddViewBinding
import com.example.kotlin.databinding.ChildViewABinding
import com.example.kotlin.databinding.ChildViewBBinding
import com.example.kotlin.utils.ToolsUtil


/**
 * Author: sym
 * Date: 2021/7/2 10:08 AM
 * Describe:   卡片切换、卡片.9阴影切图
 */
class AddViewActivity : BaseActivity<ActivityAddViewBinding>() {
    override fun createViewBinding(): ActivityAddViewBinding {
        return ActivityAddViewBinding.inflate(layoutInflater)
    }

    @SuppressLint("InflateParams")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 用 View Binding 加载子布局（替代原有的 layoutInflater.inflate）
        val childABinding = ChildViewABinding.inflate(layoutInflater, null, false)
        val childBBinding = ChildViewBBinding.inflate(layoutInflater, null, false)

        val params = RelativeLayout.LayoutParams(
            RelativeLayout.LayoutParams.MATCH_PARENT,
            RelativeLayout.LayoutParams.MATCH_PARENT
        )
        val animation = AnimationUtils.loadAnimation(this, R.anim.slow_show)

        // 2. 访问子布局控件：通过 Binding 对象调用（驼峰命名）
        viewBind.addAllViewABtn.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                // 原 childA.without_layout_a → 改为 childABinding.withoutLayoutA
                childABinding.withoutLayoutA.visibility = View.VISIBLE
                // 添加子布局的根视图：childABinding.root
                viewBind.fatherView.addView(childABinding.root, params)
                childABinding.root.startAnimation(animation)
            }
        }

        viewBind.addAllViewBBtn.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                // 原 childB.without_layout_b → 改为 childBBinding.withoutLayoutB
                childBBinding.withoutLayoutB.visibility = View.VISIBLE
                viewBind.fatherView.addView(childBBinding.root, params)
                childBBinding.root.startAnimation(animation)
            }
        }

        // 3. 修改 setLayoutClick 方法：用 Binding 访问控件
        fun setLayoutClick(status: Boolean) {
            childABinding.withoutLayoutA.isClickable = status
            childABinding.goBuyBtn.isClickable = status  // 原 go_buy_btn → goBuyBtn
            childBBinding.withoutLayoutB.isClickable = !status
            childBBinding.keyA.isClickable = !status     // 原 key_a → keyA
            childBBinding.keyB.isClickable = !status     // 原 key_b → keyB
            childBBinding.keyC.isClickable = !status     // 原 key_c → keyC
            childBBinding.moreKey.isClickable = !status  // 原 more_key → moreKey
        }

        // 4. 子布局根视图点击事件：用 Binding 的 root 或根控件
        childABinding.withoutLayoutA.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                setLayoutClick(false)
                viewBind.fatherView.removeAllViews()
                viewBind.fatherView.addView(childABinding.root, params)
                viewBind.fatherView.addView(childBBinding.root, params)
                childBBinding.root.startAnimation(animation)
            }
        }

        childBBinding.withoutLayoutB.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                setLayoutClick(true)
                viewBind.fatherView.removeAllViews()
                viewBind.fatherView.addView(childBBinding.root, params)
                viewBind.fatherView.addView(childABinding.root, params)
                childABinding.root.startAnimation(animation)
            }
        }

        viewBind.onlyAViewBtn.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                viewBind.fatherView.removeAllViews()
                childABinding.withoutLayoutA.visibility = View.GONE
                viewBind.fatherView.addView(childABinding.root, params)
                childABinding.root.startAnimation(animation)
            }
        }

        viewBind.onlyBViewBtn.setOnClickListener {
            if (ToolsUtil.isFastClick) {
                viewBind.fatherView.removeAllViews()
                childBBinding.withoutLayoutB.visibility = View.GONE
                viewBind.fatherView.addView(childBBinding.root, params)
                childBBinding.root.startAnimation(animation)
            }
        }

        // 5. 子布局内部按钮点击事件：用 Binding 访问
        childBBinding.keyA.setOnClickListener {
            Toast.makeText(this, "key_a", Toast.LENGTH_SHORT).show()
        }
        childBBinding.keyB.setOnClickListener {
            Toast.makeText(this, "key_b", Toast.LENGTH_SHORT).show()
        }
        childBBinding.keyC.setOnClickListener {
            Toast.makeText(this, "key_c", Toast.LENGTH_SHORT).show()
        }
        childBBinding.moreKey.setOnClickListener {
            Toast.makeText(this, "more_key", Toast.LENGTH_SHORT).show()
        }
        childABinding.goBuyBtn.setOnClickListener {
            Toast.makeText(this, "go_buy_btn", Toast.LENGTH_SHORT).show()
        }
    }
}