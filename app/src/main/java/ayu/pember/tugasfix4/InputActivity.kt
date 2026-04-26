package ayu.pember.tugasfix4

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import ayu.pember.tugasfix4.model.DrinkEntry
import java.util.Calendar

class InputActivity : AppCompatActivity() {

    private lateinit var dbHelper  : DatabaseHelper
    private lateinit var etLabel   : EditText
    private lateinit var etJumlah  : EditText
    private lateinit var etWaktu   : EditText
    private lateinit var etCatatan : EditText
    private lateinit var btnSimpan : Button
    private lateinit var btnBack : ImageButton
    private lateinit var chipGroup : LinearLayout

    private var selectedJenis = "Air Putih"
    private val jenisList = listOf("Air Putih", "Jus Buah", "Susu", "Teh", "Lainnya")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        dbHelper  = DatabaseHelper(this)
        etLabel   = findViewById(R.id.etLabel)
        etJumlah  = findViewById(R.id.etJumlah)
        etWaktu   = findViewById(R.id.etWaktu)
        etCatatan = findViewById(R.id.etCatatan)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnBack   = findViewById(R.id.btnBack)
        chipGroup = findViewById(R.id.chipGroup)

        setupChips()
        setupTimePicker()

        btnBack.setOnClickListener { finish() }
        btnSimpan.setOnClickListener { saveEntry() }
    }

    private fun setupChips() {
        chipGroup.removeAllViews()
        jenisList.forEach { jenis ->
            val chip = TextView(this).apply {
                text = jenis
                textSize = 13f
                setPadding(32, 16, 32, 16)
                setBackgroundResource(
                    if (jenis == selectedJenis) R.drawable.chip_selected
                    else R.drawable.chip_unselected
                )
                setTextColor(
                    if (jenis == selectedJenis)
                        ContextCompat.getColor(context, R.color.white)
                    else
                        ContextCompat.getColor(context, R.color.green_primary)
                )
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 16, 0) }
                setOnClickListener {
                    selectedJenis = jenis
                    setupChips()
                }
            }
            chipGroup.addView(chip)
        }
    }

    private fun setupTimePicker() {
        val cal    = Calendar.getInstance()
        val hour   = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)
        etWaktu.setText(String.format("%02d:%02d", hour, minute))
        etWaktu.setOnClickListener {
            TimePickerDialog(this, { _, h, m ->
                etWaktu.setText(String.format("%02d:%02d", h, m))
            }, hour, minute, true).show()
        }
    }

    private fun saveEntry() {
        val label   = etLabel.text.toString().trim()
        val jumlah  = etJumlah.text.toString().trim()
        val waktu   = etWaktu.text.toString().trim()
        val catatan = etCatatan.text.toString().trim()

        if (label.isEmpty()) {
            etLabel.error = "Nama/label wajib diisi"
            etLabel.requestFocus()
            return
        }
        if (jumlah.isEmpty()) {
            etJumlah.error = "Jumlah ml wajib diisi"
            etJumlah.requestFocus()
            return
        }
        if (waktu.isEmpty()) {
            etWaktu.error = "Waktu wajib diisi"
            etWaktu.requestFocus()
            return
        }

        val entry = DrinkEntry(
            label    = label,
            jenis    = selectedJenis,
            jumlahMl = jumlah.toInt(),
            waktu    = waktu,
            catatan  = catatan
        )

        val result = dbHelper.insertEntry(entry)
        if (result != -1L) {
            Toast.makeText(this, "Catatan berhasil disimpan", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Gagal menyimpan, coba lagi", Toast.LENGTH_SHORT).show()
        }
    }
}