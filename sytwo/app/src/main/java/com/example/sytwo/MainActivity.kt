package com.example.sytwo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // 设置按钮点击事件，跳转到不同的布局实验
        findViewById<Button>(R.id.btn_linear_layout)?.setOnClickListener {
            startActivity(Intent(this, LinearLayoutActivity::class.java))
        }
        
        findViewById<Button>(R.id.btn_table_layout)?.setOnClickListener {
            startActivity(Intent(this, TableLayoutActivity::class.java))
        }
        
        findViewById<Button>(R.id.btn_constraint_layout1)?.setOnClickListener {
            startActivity(Intent(this, ConstraintLayout1Activity::class.java))
        }
        
        findViewById<Button>(R.id.btn_constraint_layout2)?.setOnClickListener {
            startActivity(Intent(this, ConstraintLayout2Activity::class.java))
        }
    }
}

