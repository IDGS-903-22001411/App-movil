package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etTarea: EditText
    private lateinit var btnAgregar: Button
    private lateinit var rvTareas: RecyclerView
    private lateinit var adapter: TareaAdapter
    private val listaTareas = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTarea = findViewById(R.id.etTarea)
        btnAgregar = findViewById(R.id.btnAgregar)
        rvTareas = findViewById(R.id.rvTareas)

        adapter = TareaAdapter(listaTareas) { position ->
            listaTareas.removeAt(position)
            adapter.notifyItemRemoved(position)
        }

        rvTareas.layoutManager = LinearLayoutManager(this)
        rvTareas.adapter = adapter

        btnAgregar.setOnClickListener {
            val tarea = etTarea.text.toString()
            if (tarea.isNotEmpty()) {
                listaTareas.add(tarea)
                adapter.notifyItemInserted(listaTareas.size - 1)
                etTarea.text.clear()
            } else {
                Toast.makeText(this, "Escribe una tarea", Toast.LENGTH_SHORT).show()
            }
        }
    }
}