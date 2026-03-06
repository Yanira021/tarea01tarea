package com.example.room

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val database = AppDatabase.getDatabase(this)
        val repository = UserRepository(database.userDao())
        val viewModel = UserViewModel(repository)

        val btn = findViewById<Button>(R.id.btnSave)
        val input = findViewById<EditText>(R.id.etUserName)
        val status = findViewById<TextView>(R.id.tvStatus)

        btn.setOnClickListener {
            viewModel.onSaveUser(input.text.toString())
        }

        viewModel.resultMessage.observe(this, Observer { message ->
            status.text = message
        })
    }
}