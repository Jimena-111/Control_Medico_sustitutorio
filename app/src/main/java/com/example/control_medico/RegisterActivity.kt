package com.example.control_medico

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.control_medico.data.HealthRecord
import com.example.control_medico.data.AppDatabase
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Date

class RegisterActivity : AppCompatActivity() {
    private lateinit var tietNombre: TextInputEditText
    private lateinit var tietEdad: TextInputEditText
    private lateinit var tietPeso: TextInputEditText
    private lateinit var tietAltura: TextInputEditText
    private lateinit var tietPresion: TextInputEditText
    private lateinit var tietComentario: TextInputEditText
    private lateinit var btnGuardar: MaterialButton
    private val db by lazy { AppDatabase.getInstance(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        tietNombre = findViewById(R.id.tietNombre)
        tietEdad = findViewById(R.id.tietEdad)
        tietPeso = findViewById(R.id.tietPeso)
        tietAltura = findViewById(R.id.tietAltura)
        tietPresion = findViewById(R.id.tietPresion)
        tietComentario = findViewById(R.id.tietComentario)
        btnGuardar = findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            saveRecord()
        }
    }

    private fun saveRecord() {
        val name = tietNombre.text.toString().trim()
        val ageText = tietEdad.text.toString()
        val weightText = tietPeso.text.toString()
        val heightText = tietAltura.text.toString()
        val pressure = tietPresion.text.toString().trim()
        val comment = tietComentario.text.toString().trim()

        if (name.isEmpty() || ageText.isEmpty() || weightText.isEmpty() ||
            heightText.isEmpty() || pressure.isEmpty()) {
            showAlert("Error", "Todos los campos son obligatorios")
            return
        }

        val age = ageText.toIntOrNull()
        val weight = weightText.toDoubleOrNull()
        val height = heightText.toDoubleOrNull()

        if (age == null || weight == null || height == null) {
            showAlert("Error", "Verifica los valores numéricos")
            return
        }

        if (height <= 0 || weight <= 0) {
            showAlert("Error", "Peso y altura deben ser mayores a 0")
            return
        }

        val bmi = weight / (height * height)
        val record = HealthRecord(
            fullName = name,
            age = age,
            weight = weight,
            height = height,
            bloodPressure = pressure,
            comment = comment,
            bmi = bmi,
            recordDate = Date()
        )

        CoroutineScope(Dispatchers.Main).launch {
            withContext(Dispatchers.IO) {
                db.healthRecordDao().insert(record)
            }
            showAlert("Registro correcto", "Datos guardados exitosamente") {
                finish()
            }
        }
    }

    private fun showAlert(title: String, message: String, onOk: (() -> Unit)? = null) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK") { _, _ -> onOk?.invoke() }
            .show()
    }
}