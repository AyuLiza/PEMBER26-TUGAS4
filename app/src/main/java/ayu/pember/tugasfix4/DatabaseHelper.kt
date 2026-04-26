package ayu.pember.tugasfix4

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import ayu.pember.tugasfix4.model.DrinkEntry

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {

    companion object {
        const val DATABASE_NAME    = "hydrotrack.db"
        const val DATABASE_VERSION = 2

        const val TABLE_NAME  = "drink_entries"
        const val COL_ID      = "id"
        const val COL_LABEL   = "label"
        const val COL_JENIS   = "jenis"
        const val COL_JUMLAH  = "jumlah_ml"
        const val COL_WAKTU   = "waktu"
        const val COL_CATATAN = "catatan"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TABLE_NAME (
                $COL_ID      INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_LABEL   TEXT    NOT NULL,
                $COL_JENIS   TEXT    NOT NULL,
                $COL_JUMLAH  INTEGER NOT NULL,
                $COL_WAKTU   TEXT    NOT NULL,
                $COL_CATATAN TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertEntry(entry: DrinkEntry): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_LABEL,   entry.label)
            put(COL_JENIS,   entry.jenis)
            put(COL_JUMLAH,  entry.jumlahMl)
            put(COL_WAKTU,   entry.waktu)
            put(COL_CATATAN, entry.catatan)
        }
        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result
    }

    fun getAllEntries(): List<DrinkEntry> {
        val list = mutableListOf<DrinkEntry>()
        val db   = readableDatabase
        val cursor = db.query(
            TABLE_NAME, null, null, null, null, null,
            "$COL_ID DESC"
        )
        with(cursor) {
            while (moveToNext()) {
                list.add(
                    DrinkEntry(
                        id       = getInt(getColumnIndexOrThrow(COL_ID)),
                        label    = getString(getColumnIndexOrThrow(COL_LABEL)),
                        jenis    = getString(getColumnIndexOrThrow(COL_JENIS)),
                        jumlahMl = getInt(getColumnIndexOrThrow(COL_JUMLAH)),
                        waktu    = getString(getColumnIndexOrThrow(COL_WAKTU)),
                        catatan  = getString(getColumnIndexOrThrow(COL_CATATAN))
                    )
                )
            }
            close()
        }
        db.close()
        return list
    }

    fun getTotalMl(): Int {
        val db     = readableDatabase
        val cursor = db.rawQuery("SELECT SUM($COL_JUMLAH) FROM $TABLE_NAME", null)
        var total  = 0
        if (cursor.moveToFirst()) total = cursor.getInt(0)
        cursor.close()
        db.close()
        return total
    }
}