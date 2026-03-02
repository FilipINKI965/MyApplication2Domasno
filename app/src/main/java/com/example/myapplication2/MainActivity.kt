package com.example.favoritetwittersearchesapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val tags = mutableListOf(
        "AndroidFP", "Deitel", "Google", "iPhoneFP", "JavaFP", "JavaHTTP"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = TagAdapter(tags)

        findViewById<Button>(R.id.clearTagsButton).setOnClickListener {
            Toast.makeText(this, "Clear Tags clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.saveButton).setOnClickListener {
            Toast.makeText(this, "Save clicked", Toast.LENGTH_SHORT).show()
        }
    }
}