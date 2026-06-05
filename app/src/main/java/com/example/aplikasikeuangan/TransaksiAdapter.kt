package com.example.aplikasikeuangan

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class TransaksiAdapter(
    private val list: List<Transaksi>,
    private val onItemLongClick: (Transaksi) -> Unit
) : RecyclerView.Adapter<TransaksiAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvJumlah: TextView = itemView.findViewById(R.id.tvJumlah)
        val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
        val tvTipe: TextView = itemView.findViewById(R.id.tvTipe)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaksi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        val jumlahText = formatRupiah(item.jumlah)

        holder.tvNama.text = item.nama
        holder.tvTanggal.text = item.tanggal

        if (item.tipe == "pemasukan") {
            holder.tvTipe.text = "+"
            holder.tvTipe.setTextColor(Color.rgb(22, 163, 74))
            holder.tvTipe.setBackgroundResource(R.drawable.simple_income)
            holder.tvJumlah.text = "+ $jumlahText"
            holder.tvJumlah.setTextColor(Color.rgb(22, 163, 74))
        } else {
            holder.tvTipe.text = "−"
            holder.tvTipe.setTextColor(Color.rgb(220, 38, 38))
            holder.tvTipe.setBackgroundResource(R.drawable.simple_expense)
            holder.tvJumlah.text = "- $jumlahText"
            holder.tvJumlah.setTextColor(Color.rgb(220, 38, 38))
        }

        holder.itemView.setOnLongClickListener {
            onItemLongClick(item)
            true
        }
    }

    override fun getItemCount(): Int = list.size

    private fun formatRupiah(nilai: Long): String {
        return NumberFormat.getCurrencyInstance(Locale("id", "ID"))
            .format(nilai)
            .replace(",00", "")
    }
}
