package com.example.ladymobile.note

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ladymobile.data.entity.NoteEntity
import com.example.ladymobile.databinding.ItemNoteBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class NoteAdapter(
    private var notes: List<NoteEntity>,
    private val noteFragment: NoteFragment
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        with(holder.binding) {
            tvTitle.text = note.title
            tvContent.text = note.content

            root.setOnClickListener { view ->
                Snackbar.make(view, "Clicked: ${note.title}", Snackbar.LENGTH_SHORT).show()
            }

            btnDelete.setOnClickListener {
                MaterialAlertDialogBuilder(holder.itemView.context)
                    .setTitle("Hapus Catatan")
                    .setMessage("Apakah kamu yakin ingin menghapus catatan ini?")
                    .setPositiveButton("Ya") { dialog, _ ->
                        noteFragment.deleteNote(note)
                        dialog.dismiss()
                    }
                    .setNegativeButton("Batal") { dialog, _ ->
                        dialog.dismiss()
                    }
                    .show()
            }
        }
    }

    override fun getItemCount(): Int = notes.size

    fun updateData(newNotes: List<NoteEntity>) {
        this.notes = newNotes
        notifyDataSetChanged()
    }
}
