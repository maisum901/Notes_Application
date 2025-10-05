package com.example.notesapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.notesapplication.databinding.ActivityNoteDetailBinding

class NoteDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNoteDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoteDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title") ?: ""
        val desc = intent.getStringExtra("description") ?: ""

        binding.detailTitle.text = title
        binding.detailDescription.text = desc
    }
}
