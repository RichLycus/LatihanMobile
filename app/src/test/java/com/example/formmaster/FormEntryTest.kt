package com.example.formmaster

import org.junit.Assert.*
import org.junit.Test

class FormEntryTest {

    @Test
    fun `validate should return valid when all inputs are correct`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "john@example.com",
            phone = "081234567890",
            address = "Jl. Example No. 123"
        )
        
        assertTrue(result.isValid)
        assertTrue(result.errors.isEmpty())
    }

    @Test
    fun `validate should return invalid when name is empty`() {
        val result = FormEntry.validate(
            name = "",
            email = "john@example.com",
            phone = "081234567890",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Nama") })
    }

    @Test
    fun `validate should return invalid when name is too short`() {
        val result = FormEntry.validate(
            name = "A",
            email = "john@example.com",
            phone = "081234567890",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("minimal 2 karakter") })
    }

    @Test
    fun `validate should return invalid when email is empty`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "",
            phone = "081234567890",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Email") })
    }

    @Test
    fun `validate should return invalid when email format is wrong`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "invalid-email",
            phone = "081234567890",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Format email") })
    }

    @Test
    fun `validate should return invalid when phone is empty`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "john@example.com",
            phone = "",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("telepon") })
    }

    @Test
    fun `validate should return invalid when phone is too short`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "john@example.com",
            phone = "081234",
            address = "Jl. Example No. 123"
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("10-15 digit") })
    }

    @Test
    fun `validate should return invalid when address is empty`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "john@example.com",
            phone = "081234567890",
            address = ""
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Alamat") })
    }

    @Test
    fun `validate should return invalid when address is too short`() {
        val result = FormEntry.validate(
            name = "John Doe",
            email = "john@example.com",
            phone = "081234567890",
            address = "Jl."
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("minimal 5 karakter") })
    }

    @Test
    fun `validate should return multiple errors when multiple inputs are wrong`() {
        val result = FormEntry.validate(
            name = "",
            email = "invalid-email",
            phone = "123",
            address = ""
        )
        
        assertFalse(result.isValid)
        assertTrue(result.errors.size >= 4)
    }
}