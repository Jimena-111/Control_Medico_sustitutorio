package com.example.control_medico.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.control_medico.R
import com.example.control_medico.data.HealthRecord
import com.example.control_medico.utils.DateTimeHelper
import java.text.DecimalFormat

class HealthRecordAdapter(
    private val onItemClick: (HealthRecord) -> Unit
) : RecyclerView.Adapter<HealthRecordAdapter.ViewHolder>() {

    private var records = listOf<HealthRecord>()

    fun submitList(list: List<HealthRecord>) {
        records = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_health_record, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(records[position])
    }

    override fun getItemCount() = records.size

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        private val tvIMC: TextView = itemView.findViewById(R.id.tvIMC)
        private val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
        private val ivMenu: ImageView = itemView.findViewById(R.id.ivMenu)

        fun bind(record: HealthRecord) {
            val df = DecimalFormat("#.##")
            tvNombre.text = record.fullName
            tvIMC.text = "IMC: ${df.format(record.bmi)}"
            tvFecha.text = DateTimeHelper.formatDate(record.recordDate)
            itemView.setOnClickListener { onItemClick(record) }
        }
    }
}