package com.example.ladymobile.note

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ladymobile.data.AppDatabase
import com.example.ladymobile.data.entity.NoteEntity
import com.example.ladymobile.databinding.FragmentNoteBinding
import kotlinx.coroutines.launch

class NoteFragment : Fragment() {

    private var _binding: FragmentNoteBinding? = null
    private val binding get() = _binding!!
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.fabAddNote.setOnClickListener {
            val ctx = context ?: return@setOnClickListener
            val intent = Intent(ctx, NoteFormActivity::class.java)
            startActivity(intent)
        }

        fetchNotes()
    }

    override fun onResume() {
        super.onResume()
        fetchNotes()
    }

    private fun setupRecyclerView() {
        val ctx = context ?: return
        noteAdapter = NoteAdapter(emptyList(), this)
        val layoutManager = LinearLayoutManager(ctx)
        binding.rvNotes.layoutManager = layoutManager
        binding.rvNotes.addItemDecoration(
            DividerItemDecoration(ctx, layoutManager.orientation)
        )
        binding.rvNotes.adapter = noteAdapter
    }

    fun fetchNotes() {
        lifecycleScope.launch {
            try {
                val ctx = context ?: return@launch
                val notes = AppDatabase.getInstance(ctx).noteDao().getAll()
                _binding?.let { binding ->
                    noteAdapter.updateData(notes)

                    if (notes.isEmpty()) {
                        binding.tvEmptyNotes.visibility = View.VISIBLE
                        binding.rvNotes.visibility = View.GONE
                    } else {
                        binding.tvEmptyNotes.visibility = View.GONE
                        binding.rvNotes.visibility = View.VISIBLE
                    }
                }
            } catch (e: Exception) {
                context?.let { ctx ->
                    Toast.makeText(ctx, "Gagal memuat catatan: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun deleteNote(note: NoteEntity) {
        lifecycleScope.launch {
            try {
                val ctx = context ?: return@launch
                AppDatabase.getInstance(ctx).noteDao().delete(note)
                Toast.makeText(ctx, "Catatan dihapus", Toast.LENGTH_SHORT).show()
                fetchNotes()
            } catch (e: Exception) {
                context?.let { ctx ->
                    Toast.makeText(ctx, "Gagal menghapus: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
