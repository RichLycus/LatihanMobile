package com.example.formmaster

import android.util.Patterns
import java.text.SimpleDateFormat
import java.util.*

data class FormEntry(
    val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val message: String = "",
    val createdAt: String = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
) {
    companion object {
        fun validate(
            name: String,
            email: String,
            phone: String,
            address: String
        ): ValidationResult {
            val errors = mutableListOf<String>()

            // Validate name
            if (name.trim().isEmpty()) {
                errors.add("Nama harus diisi")
            } else if (name.trim().length < 2) {
                errors.add("Nama minimal 2 karakter")
            }

            // Validate email
            if (email.trim().isEmpty()) {
                errors.add("Email harus diisi")
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                errors.add("Format email tidak valid")
            }

            // Validate phone
            val cleanPhone = phone.replace("[^0-9]".toRegex(), "")
            if (phone.trim().isEmpty()) {
                errors.add("Nomor telepon harus diisi")
            } else if (cleanPhone.length < 10 || cleanPhone.length > 15) {
                errors.add("Nomor telepon harus 10-15 digit")
            }

            // Validate address
            if (address.trim().isEmpty()) {
                errors.add("Alamat harus diisi")
            } else if (address.trim().length < 5) {
                errors.add("Alamat minimal 5 karakter")
            }

            return ValidationResult(
                isValid = errors.isEmpty(),
                errors = errors
            )
        }
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)