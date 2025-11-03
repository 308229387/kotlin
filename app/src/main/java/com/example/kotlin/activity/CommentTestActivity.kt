package com.example.kotlin.activity

import android.graphics.Typeface
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlin.R
import com.example.kotlin.fragment.AddCommentFragment
import com.example.kotlin.databinding.ActivityCommentLayoutBinding
import com.example.kotlin.databinding.NewsViewFooterLayoutBinding

class CommentTestActivity : AppCompatActivity() {
    private var dialogFragment: AddCommentFragment = AddCommentFragment()
    // 声明主布局Binding（子布局通过主布局的include id关联，无需单独声明）
    private lateinit var binding: ActivityCommentLayoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 用View Binding加载主布局（替换原setContentView和合成导入）
        binding = ActivityCommentLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. 绑定子布局（关键修正：include id是toolbar_container_frame，对应布局文件）
        val footerBinding = NewsViewFooterLayoutBinding.bind(binding.toolbarContainerFrame.root)

        // 3. 顶部"写评论"点击事件（通过子布局Binding访问wright_box，匹配布局结构）
        footerBinding.wrightBox.setOnClickListener {
            dialogFragment.show(supportFragmentManager, "")
        }

        // 4. 评论发送回调（逻辑不变）
        dialogFragment.setSendListener(object : AddCommentFragment.ActionListener {
            override fun send(str: String) {
                if (str.isNotEmpty()) {
                    Toast.makeText(this@CommentTestActivity, str, Toast.LENGTH_SHORT).show()
                }
            }
        })

        // 5. 底部收藏按钮操作（通过子布局Binding访问footer_favorite）
        footerBinding.footerFavorite.setStatus(true)
        footerBinding.footerFavorite.setOnClickListener {
            val status = footerBinding.footerFavorite.isChecked()
            footerBinding.footerFavorite.setStatus(status)
        }

        // 6. 字体设置（通过主布局Binding访问comment_emoji和comment_text，匹配布局id）
        val typeface: Typeface = Typeface.createFromAsset(assets, "fonts/YouSheBiaoTiHei.ttf")
        binding.commentEmoji.typeface = typeface  // 布局id: comment_emoji → 驼峰命名commentEmoji
        binding.commentText.typeface = typeface   // 布局id: comment_text → 驼峰命名commentText

        // 7. 输入框和表情点击事件（通过主布局Binding访问）
        binding.commentText.setOnClickListener {
            dialogFragment.show(supportFragmentManager, "")
        }
        binding.commentEmoji.setOnClickListener {
            dialogFragment.show(supportFragmentManager, "VideoCommentExpress")
        }
    }
}