package com.example.formmaster

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DataListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var cardEmptyState: CardView
    private lateinit var tvDataCount: TextView
    private lateinit var dbHelper: DatabaseHelper
    private lateinit var formAdapter: FormAdapter
    private var formList = mutableListOf<FormEntry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_list)

        // Setup action bar
        setupActionBar()

        // Initialize views
        recyclerView = findViewById(R.id.recyclerView)
        cardEmptyState = findViewById(R.id.cardEmptyState)
        tvDataCount = findViewById(R.id.tvDataCount)

        // Initialize database helper
        dbHelper = DatabaseHelper(this)

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )

        // Initialize adapter
        formAdapter = FormAdapter(formList) { formEntry ->
            showDeleteConfirmation(formEntry)
        }
        recyclerView.adapter = formAdapter

        // Load data
        loadData()
    }

    private fun setupActionBar() {
        supportActionBar?.apply {
            title = "Data Tersimpan"
            setDisplayHomeAsUpEnabled(true)
        }
    }

    private fun loadData() {
        formList.clear()
        formList.addAll(dbHelper.getAllForms())
        formAdapter.notifyDataSetChanged()
        updateUI()
    }

    private fun updateUI() {
        val count = formList.size
        
        if (count == 0) {
            recyclerView.visibility = View.GONE
            cardEmptyState.visibility = View.VISIBLE
            tvDataCount.text = "Tidak ada data"
        } else {
            recyclerView.visibility = View.VISIBLE
            cardEmptyState.visibility = View.GONE
            tvDataCount.text = "$count data"
        }
    }

    private fun showDeleteConfirmation(formEntry: FormEntry) {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Hapus")
            .setMessage("Apakah Anda yakin ingin menghapus data ${formEntry.name}?")
            .setPositiveButton("Ya, Hapus") { dialog, _ ->
                deleteForm(formEntry.id)
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun deleteForm(id: Int) {
        val result = dbHelper.deleteForm(id)
        
        if (result > 0) {
            Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
            loadData()
        } else {
            Toast.makeText(this, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}
