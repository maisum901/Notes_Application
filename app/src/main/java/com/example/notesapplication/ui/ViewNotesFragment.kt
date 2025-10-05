package com.example.notesapplication.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope // 1. Ensure this is imported
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapplication.NoteDetailActivity
import com.example.notesapplication.data.NoteDatabase
import com.example.notesapplication.databinding.FragmentViewNotesBinding
import kotlinx.coroutines.launch // 2. Ensure this is imported

class ViewNotesFragment : Fragment() {
    private var _binding: FragmentViewNotesBinding? = null
    private val binding get() = _binding!!
    // 3. Remove the lateinit var for db here
    private lateinit var adapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentViewNotesBinding.inflate(inflater, container, false)
        // 4. Remove database initialization from here
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState) // Good practice to call super

        setupRecyclerView()

        // 5. Launch a coroutine to initialize DB and observe data
        lifecycleScope.launch {
            val db = NoteDatabase.getDatabase(requireContext())
            db.noteDao().getAllNotes().observe(viewLifecycleOwner) { list ->
                adapter.submitList(list)
                binding.emptyView.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = NoteAdapter { note ->
            // open NoteDetailActivity passing title + description
            val intent = Intent(requireContext(), NoteDetailActivity::class.java).apply {
                putExtra("title", note.title)
                putExtra("description", note.description)
            }
            startActivity(intent)
        }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
