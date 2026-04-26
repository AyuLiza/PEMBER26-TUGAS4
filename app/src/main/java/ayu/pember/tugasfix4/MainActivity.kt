package ayu.pember.tugasfix4

import android.content.Intent
import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ayu.pember.tugasfix4.adapter.DrinkAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper   : DatabaseHelper
    private lateinit var adapter    : DrinkAdapter
    private lateinit var recycler   : RecyclerView
    private lateinit var tvProgress : TextView
    private lateinit var tvPersen   : TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var fab        : FloatingActionButton

    private val TARGET_ML = 2500

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper    = DatabaseHelper(this)
        recycler    = findViewById(R.id.recyclerView)
        tvProgress  = findViewById(R.id.tvProgress)
        tvPersen    = findViewById(R.id.tvPersen)
        progressBar = findViewById(R.id.progressBar)
        fab         = findViewById(R.id.fab)

        adapter = DrinkAdapter(mutableListOf())
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        fab.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        val entries = dbHelper.getAllEntries()
        val totalMl = dbHelper.getTotalMl()
        val persen  = ((totalMl.toFloat() / TARGET_ML) * 100).toInt().coerceAtMost(100)

        adapter.updateData(entries)
        tvProgress.text      = "$totalMl / $TARGET_ML ml"
        tvPersen.text        = "$persen%"
        progressBar.progress = persen
    }
}