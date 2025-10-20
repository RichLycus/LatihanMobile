package com.example.formmaster

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etAddress: TextInputEditText
    private lateinit var etMessage: TextInputEditText
    
    private lateinit var tilName: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPhone: TextInputLayout
    private lateinit var tilAddress: TextInputLayout
    
    private lateinit var btnSubmit: Button
    private lateinit var btnViewData: Button
    
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etAddress = findViewById(R.id.etAddress)
        etMessage = findViewById(R.id.etMessage)
        
        tilName = findViewById(R.id.tilName)
        tilEmail = findViewById(R.id.tilEmail)
        tilPhone = findViewById(R.id.tilPhone)
        tilAddress = findViewById(R.id.tilAddress)
        
        btnSubmit = findViewById(R.id.btnSubmit)
        btnViewData = findViewById(R.id.btnViewData)
        
        // Initialize database helper
        dbHelper = DatabaseHelper(this)
        
        setupListeners()
    }

    private fun setupListeners() {
        btnSubmit.setOnClickListener {
            submitForm()
        }
        
        btnViewData.setOnClickListener {
            openDataListActivity()
        }
        
        // Clear errors when user starts typing
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                clearAllErrors()
            }
        }
        
        etName.addTextChangedListener(textWatcher)
        etEmail.addTextChangedListener(textWatcher)
        etPhone.addTextChangedListener(textWatcher)
        etAddress.addTextChangedListener(textWatcher)
    }

    private fun submitForm() {
        clearAllErrors()
        
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val phone = etPhone.text.toString()
        val address = etAddress.text.toString()
        val message = etMessage.text.toString()
        
        // Validate input
        val validationResult = FormEntry.validate(name, email, phone, address)
        
        if (!validationResult.isValid) {
            showValidationErrors(validationResult.errors)
            Toast.makeText(this, "Mohon perbaiki kesalahan di form", Toast.LENGTH_SHORT).show()
            return
        }
        
        // Show loading state
        showLoadingState()
        
        // Create form entry
        val formEntry = FormEntry(
            name = name.trim(),
            email = email.trim(),
            phone = phone.trim(),
            address = address.trim(),
            message = message.trim()
        )
        
        // Insert to database
        val result = dbHelper.insertForm(formEntry)
        
        if (result != -1L) {
            showSuccessAnimation()
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
            clearForm()
        } else {
            Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
            btnSubmit.text = "Simpan Data"
            btnSubmit.isEnabled = true
        }
    }

    private fun clearAllErrors() {
        tilName.error = null
        tilEmail.error = null
        tilPhone.error = null
        tilAddress.error = null
    }

    private fun showValidationErrors(errors: List<String>) {
        errors.forEach { error ->
            when {
                error.contains("Nama") -> tilName.error = error
                error.contains("Email") -> tilEmail.error = error
                error.contains("telepon") -> tilPhone.error = error
                error.contains("Alamat") -> tilAddress.error = error
            }
        }
    }

    private fun showLoadingState() {
        btnSubmit.text = "Menyimpan..."
        btnSubmit.isEnabled = false
    }

    private fun showSuccessAnimation() {
        btnSubmit.text = "Tersimpan"
        btnSubmit.postDelayed({
            btnSubmit.text = "Simpan Data"
            btnSubmit.isEnabled = true
        }, 1500)
    }

    private fun clearForm() {
        etName.text?.clear()
        etEmail.text?.clear()
        etPhone.text?.clear()
        etAddress.text?.clear()
        etMessage.text?.clear()
    }

    private fun openDataListActivity() {
        val intent = Intent(this, DataListActivity::class.java)
        startActivity(intent)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}