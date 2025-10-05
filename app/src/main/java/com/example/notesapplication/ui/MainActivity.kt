package com.example.notesapplication.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.notesapplication.R
import com.example.notesapplication.databinding.ActivityMainBinding
import com.example.notesapplication.ui.AddNoteFragment
import com.example.notesapplication.ui.ViewNotesFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nav: BottomNavigationView = binding.bottomNav

        // Default fragment on launch
        replaceFragment(AddNoteFragment())
        nav.selectedItemId = R.id.nav_add

        nav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_add -> {
                    replaceFragment(AddNoteFragment())
                    true
                }
                R.id.nav_view -> {
                    replaceFragment(ViewNotesFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
