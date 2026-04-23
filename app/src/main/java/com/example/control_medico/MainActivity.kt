package com.example.control_medico

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.control_medico.adapter.HealthRecordAdapter
import com.example.control_medico.data.AppDatabase
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var rvControles: RecyclerView
    private lateinit var btnNuevo: MaterialButton
    private lateinit var adapter: HealthRecordAdapter
    private val db by lazy { AppDatabase.getInstance(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvControles = findViewById(R.id.rvControles)
        btnNuevo = findViewById(R.id.btnNuevo)

        setupRecyclerView()
        loadRecords()

        btnNuevo.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadRecords()
    }

    private fun setupRecyclerView() {
        adapter = HealthRecordAdapter { record ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("record_id", record.id)
            startActivity(intent)
        }
        rvControles.layoutManager = LinearLayoutManager(this)
        rvControles.adapter = adapter
    }

    private fun loadRecords() {
        lifecycleScope.launch {
            db.healthRecordDao().getAllRecords().collect { records ->
                adapter.submitList(records)
            }
        }
    }
}