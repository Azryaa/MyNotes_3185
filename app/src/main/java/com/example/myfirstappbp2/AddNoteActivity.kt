package com.example.myfirstappbp2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class AddNoteActivity : AppCompatActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etContent: EditText
    private lateinit var rgPriority: RadioGroup
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        etTitle = findViewById(R.id.et_title)
        etContent = findViewById(R.id.et_content)
        rgPriority = findViewById(R.id.rg_priority)
        btnSave = findViewById(R.id.btn_save)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()
            val selectedId = rgPriority.checkedRadioButtonId

            if (title.isEmpty() || content.isEmpty() || selectedId == -1) {
                Toast.makeText(
                    this,
                    getString(R.string.validation_fill_all),
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val rb: RadioButton = findViewById(selectedId)
            val priority = rb.text.toString()

            val newNote = Note(title, content, priority)
            NoteRepository.notes.add(newNote)

            Toast.makeText(this, getString(R.string.note_saved), Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
