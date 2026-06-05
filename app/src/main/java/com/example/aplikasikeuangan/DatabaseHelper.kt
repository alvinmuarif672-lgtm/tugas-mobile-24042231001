package com.example.aplikasikeuangan

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "keuangan.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "transaksi"

        private const val COL_ID = "id"
        private const val COL_NAMA = "nama"
        private const val COL_JUMLAH = "jumlah"
        private const val COL_TIPE = "tipe"
        private const val COL_TANGGAL = "tanggal"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT NOT NULL,
                $COL_JUMLAH INTEGER NOT NULL,
                $COL_TIPE TEXT NOT NULL,
                $COL_TANGGAL TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun tambahTransaksi(nama: String, jumlah: Long, tipe: String): Long {
        val tanggalSekarang = SimpleDateFormat("dd/MM/yyyy", Locale("id", "ID")).format(Date())
        val values = ContentValues().apply {
            put(COL_NAMA, nama)
            put(COL_JUMLAH, jumlah)
            put(COL_TIPE, tipe)
            put(COL_TANGGAL, tanggalSekarang)
        }

        return writableDatabase.use { db ->
            db.insert(TABLE_NAME, null, values)
        }
    }

    fun getSemuaTransaksi(): MutableList<Transaksi> {
        val list = mutableListOf<Transaksi>()

        readableDatabase.use { db ->
            db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COL_ID DESC", null).use { cursor ->
                while (cursor.moveToNext()) {
                    list.add(
                        Transaksi(
                            id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                            nama = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA)),
                            jumlah = cursor.getLong(cursor.getColumnIndexOrThrow(COL_JUMLAH)),
                            tipe = cursor.getString(cursor.getColumnIndexOrThrow(COL_TIPE)),
                            tanggal = cursor.getString(cursor.getColumnIndexOrThrow(COL_TANGGAL))
                        )
                    )
                }
            }
        }

        return list
    }

    fun hapusTransaksi(id: Int): Int {
        return writableDatabase.use { db ->
            db.delete(TABLE_NAME, "$COL_ID=?", arrayOf(id.toString()))
        }
    }
}
