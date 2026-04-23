package com.example.control_medico

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.control_medico.data.AppDatabase
import com.example.control_medico.data.HealthRecord
import com.example.control_medico.utils.DateTimeHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.DecimalFormat

class DetailActivity : AppCompatActivity() {
    private lateinit var tvFechaHora: TextView
    private lateinit var tvNombreCompleto: TextView
    private lateinit var tvEdad: TextView
    private lateinit var tvAltura: TextView
    private lateinit var tvPresion: TextView
    private lateinit var tvComentario: TextView
    private lateinit var tvIMC: TextView
    private lateinit var btnEliminar: Button

    private val db by lazy { AppDatabase.getInstance(this) }
    private var recordId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        tvFechaHora = findViewById(R.id.tvFechaHora)
        tvNombreCompleto = findViewById(R.id.tvNombreCompleto)
        tvEdad = findViewById(R.id.tvEdad)
        tvAltura = findViewById(R.id.tvAltura)
        tvPresion = findViewById(R.id.tvPresion)
        tvComentario = findViewById(R.id.tvComentario)
        tvIMC = findViewById(R.id.tvIMC)
        btnEliminar = findViewById(R.id.btnEliminar)

        recordId = intent.getIntExtra("record_id", -1)
        if (recordId == -1) {
            finish()
            return
        }

        loadRecord()

        btnEliminar.setOnClickListener {
            confirmDelete()
        }
    }

    private fun loadRecord() {
        CoroutineScope(Dispatchers.Main).launch {
            val record = withContext(Dispatchers.IO) {
                db.healthRecordDao().getRecordById(recordId)
            }
            record?.let {
                displayRecord(it)
            }
        }
    }

    private fun displayRecord(record: HealthRecord) {
        val df = DecimalFormat("#.##")

        tvFechaHora.text = DateTimeHelper.formatDateTime(record.recordDate)
        tvNombreCompleto.text = record.fullName
        tvEdad.text = "${record.age} años"
        tvAltura.text = "${record.height} m"
        tvPresion.text = record.bloodPressure
        tvComentario.text = record.comment.ifEmpty { "Sin comentarios" }

        val bmiText = "${df.format(record.bmi)} - ${getBmiCategory(record.bmi)}"
        tvIMC.text = bmiText
    }

    private fun getBmiCategory(bmi: Double): String {
        return when {
            bmi < 18.5 -> "Bajo peso"
            bmi < 25 -> "Peso normal"
            bmi < 30 -> "Sobrepeso"
            else -> "Obesidad"
        }
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle("Eliminar registro")
            .setMessage("¿Estás seguro de que deseas eliminar este control médico?")
            .setPositiveButton("Eliminar") { _, _ ->
                deleteRecord()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun deleteRecord() {
        CoroutineScope(Dispatchers.Main).launch {
            withContext(Dispatchers.IO) {
                val record = db.healthRecordDao().getRecordById(recordId)
                record?.let {
                    db.healthRecordDao().delete(it)
                }
            }
            finish()
        }
    }
}