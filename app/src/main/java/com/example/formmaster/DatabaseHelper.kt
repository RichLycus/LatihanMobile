package com.example.formmaster

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.*

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "FormMaster.db"
        private const val DATABASE_VERSION = 1
        
        // Table name
        private const val TABLE_FORM_ENTRIES = "form_entries"
        
        // Column names
        private const val COLUMN_ID = "id"
        private const val COLUMN_NAME = "name"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_PHONE = "phone"
        private const val COLUMN_ADDRESS = "address"
        private const val COLUMN_MESSAGE = "message"
        private const val COLUMN_CREATED_AT = "created_at"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_FORM_ENTRIES (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NAME TEXT NOT NULL,
                $COLUMN_EMAIL TEXT NOT NULL,
                $COLUMN_PHONE TEXT NOT NULL,
                $COLUMN_ADDRESS TEXT NOT NULL,
                $COLUMN_MESSAGE TEXT,
                $COLUMN_CREATED_AT TEXT NOT NULL
            )
        """.trimIndent()
        
        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_FORM_ENTRIES")
        onCreate(db)
    }

    // Insert new form entry
    fun insertForm(formEntry: FormEntry): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAME, formEntry.name)
            put(COLUMN_EMAIL, formEntry.email)
            put(COLUMN_PHONE, formEntry.phone)
            put(COLUMN_ADDRESS, formEntry.address)
            put(COLUMN_MESSAGE, formEntry.message)
            put(COLUMN_CREATED_AT, formEntry.createdAt)
        }
        
        return db.insert(TABLE_FORM_ENTRIES, null, values)
    }

    // Get all form entries
    fun getAllForms(): List<FormEntry> {
        val formList = mutableListOf<FormEntry>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_FORM_ENTRIES ORDER BY $COLUMN_ID DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val form = FormEntry(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)),
                    address = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ADDRESS)),
                    message = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MESSAGE)) ?: "",
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT))
                )
                formList.add(form)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return formList
    }

    // Delete form entry by id
    fun deleteForm(id: Int): Int {
        val db = writableDatabase
        return db.delete(TABLE_FORM_ENTRIES, "$COLUMN_ID = ?", arrayOf(id.toString()))
    }

    // Get count of form entries
    fun getFormsCount(): Int {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM $TABLE_FORM_ENTRIES", null)
        cursor.moveToFirst()
        val count = cursor.getInt(0)
        cursor.close()
        return count
    }
}