package com.example.module3casestudy2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import project.casestudy1.R

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var contactAdapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        val contacts = ContactDataGenerator.generateContacts()
        
        contactAdapter = ContactAdapter(contacts) { contact ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("contact", contact)
            startActivity(intent)
        }
        
        recyclerView.adapter = contactAdapter
    }
}