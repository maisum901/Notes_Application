package com.example.notesapplication.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.notesapplication.data.Note
import com.example.notesapplication.data.NoteDatabase
import com.example.notesapplication.databinding.FragmentAddNoteBinding // 1. Import the generated binding class
import kotlinx.coroutines.launch
// import kotlinx.android.synthetic.main.fragment_add_note.* // 2. Remove the deprecated import

class AddNoteFragment : Fragment() {

    // 3. Declare a binding variable
    private var _binding: FragmentAddNoteBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 4. Inflate the layout using the binding class
        _binding = FragmentAddNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState) // It's good practice to call super

        // 5. Access views through the binding object
        binding.saveButton.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            val desc = binding.editDescription.text.toString().trim()

            if (title.isNotEmpty() && desc.isNotEmpty()) {
                val note = Note(title = title, description = desc)
                lifecycleScope.launch {
                    context?.let {
                        NoteDatabase.getDatabase(it).noteDao().insert(note)
                        Toast.makeText(it, "Note saved!", Toast.LENGTH_SHORT).show()

                        // Optional: Navigate back after saving
                        // findNavController().popBackStack()
                    }
                }
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 6. Clean up the binding reference to avoid memory leaks
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
