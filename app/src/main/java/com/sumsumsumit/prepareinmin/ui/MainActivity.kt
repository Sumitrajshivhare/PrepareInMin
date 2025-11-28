package com.sumsumsumit.prepareinmin.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sumsumsumit.prepareinmin.R
import com.sumsumsumit.prepareinmin.model.Category

// MainActivity — Entry point for category selection and navigation
// Architecture: MVP (Model-View-Presenter)
// UI shows list of learning topics (Java, Spring Boot, etc.)

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // List of available topics
        val topics = listOf(
            Category(1, "Java", R.drawable.ic_java),
            Category(2, "Spring Boot", R.drawable.ic_spring),
            Category(3, "Microservices", R.drawable.ic_microservices),
            Category(4, "System Design", R.drawable.ic_system_design),
            Category(5, "Data Structures", R.drawable.ic_dsa),
            Category(6, "Design Patterns", R.drawable.ic_design_pattern),
            Category(7, "JavaScript", R.drawable.ic_js),
            Category(8, "Python", R.drawable.ic_python),
            Category(9, "AI Agents", R.drawable.ic_ai)
        )

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = CategoryAdapter(topics) { category ->
            // Navigate to FlashCardActivity
            val intent = Intent(this, FlashCardActivity::class.java)
            intent.putExtra(FlashCardActivity.EXTRA_TOPIC, category.title)
            startActivity(intent)
        }
    }
}
