package com.example.aplikasikeuangan

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var tvSaldo: TextView
    private lateinit var tvKosong: TextView
    private lateinit var tvPemasukan: TextView
    private lateinit var tvPengeluaran: TextView
    private lateinit var btnTambah: Button
    private lateinit var rvTransaksi: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        tvSaldo = findViewById(R.id.tvSaldo)
        tvKosong = findViewById(R.id.tvKosong)
        tvPemasukan = findViewById(R.id.tvPemasukan)
        tvPengeluaran = findViewById(R.id.tvPengeluaran)
        btnTambah = findViewById(R.id.btnTambah)
        rvTransaksi = findViewById(R.id.rvTransaksi)

        rvTransaksi.layoutManager = LinearLayoutManager(this)
        rvTransaksi.setHasFixedSize(true)

        btnTambah.setOnClickListener {
            startActivity(Intent(this, TambahTransaksiActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        tampilkanData()
    }

    private fun tampilkanData() {
        val data = dbHelper.getSemuaTransaksi()
        var saldo = 0L
        var totalPemasukan = 0L
        var totalPengeluaran = 0L

        for (transaksi in data) {
            if (transaksi.tipe == "pemasukan") {
                saldo += transaksi.jumlah
                totalPemasukan += transaksi.jumlah
            } else {
                saldo -= transaksi.jumlah
                totalPengeluaran += transaksi.jumlah
            }
        }

        tvSaldo.text = formatRupiah(saldo)
        tvPemasukan.text = formatRupiah(totalPemasukan)
        tvPengeluaran.text = formatRupiah(totalPengeluaran)
        tvKosong.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE

        rvTransaksi.adapter = TransaksiAdapter(data) { transaksi ->
            konfirmasiHapus(transaksi)
        }
    }

    private fun konfirmasiHapus(transaksi: Transaksi) {
        AlertDialog.Builder(this)
            .setTitle("Hapus transaksi?")
            .setMessage("Transaksi \"${transaksi.nama}\" akan dihapus.")
            .setPositiveButton("Hapus") { _, _ ->
                val hasil = dbHelper.hapusTransaksi(transaksi.id)
                if (hasil > 0) {
                    Toast.makeText(this, "Transaksi berhasil dihapus", Toast.LENGTH_SHORT).show()
                    tampilkanData()
                } else {
                    Toast.makeText(this, "Transaksi gagal dihapus", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun formatRupiah(nilai: Long): String {
        return NumberFormat.getCurrencyInstance(Locale("id", "ID"))
            .format(nilai)
            .replace(",00", "")
    }
}
