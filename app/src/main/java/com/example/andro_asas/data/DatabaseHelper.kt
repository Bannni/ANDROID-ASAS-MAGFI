package com.example.andro_asas.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class UserProfile(
    val fullName: String,
    val email: String,
    val bio: String,
    val phone: String
)

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {
    companion object {
        private const val DATABASE_NAME = "andro_asas.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_USERS = "users"
        private const val COL_ID = "id"
        private const val COL_FULL_NAME = "full_name"
        private const val COL_EMAIL = "email"
        private const val COL_PASSWORD = "password"
        private const val COL_BIO = "bio"
        private const val COL_PHONE = "phone"

        private const val TABLE_SESSION = "session"
        private const val COL_SESSION_ID = "id"
        private const val COL_LOGGED_IN_EMAIL = "logged_in_email"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_USERS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_FULL_NAME TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL UNIQUE,
                $COL_PASSWORD TEXT NOT NULL,
                $COL_BIO TEXT DEFAULT '',
                $COL_PHONE TEXT DEFAULT ''
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE $TABLE_SESSION (
                $COL_SESSION_ID INTEGER PRIMARY KEY,
                $COL_LOGGED_IN_EMAIL TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SESSION")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun isEmailExists(email: String): Boolean {
        val normalizedEmail = email.trim().lowercase()
        readableDatabase.rawQuery(
            "SELECT 1 FROM $TABLE_USERS WHERE $COL_EMAIL = ? LIMIT 1",
            arrayOf(normalizedEmail)
        ).use { cursor ->
            return cursor.moveToFirst()
        }
    }

    fun registerUser(name: String, email: String, password: String): Boolean {
        val values = ContentValues().apply {
            put(COL_FULL_NAME, name.trim())
            put(COL_EMAIL, email.trim().lowercase())
            put(COL_PASSWORD, password)
            put(COL_BIO, "Anggota terdaftar.")
            put(COL_PHONE, "")
        }
        val rowId = writableDatabase.insert(TABLE_USERS, null, values)
        return rowId != -1L
    }

    fun validateLogin(email: String, password: String): Boolean {
        val normalizedEmail = email.trim().lowercase()
        if (normalizedEmail.isEmpty()) return false

        readableDatabase.rawQuery(
            "SELECT 1 FROM $TABLE_USERS WHERE $COL_EMAIL = ? AND $COL_PASSWORD = ? LIMIT 1",
            arrayOf(normalizedEmail, password)
        ).use { cursor ->
            return cursor.moveToFirst()
        }
    }

    fun setLoggedInUser(email: String) {
        val values = ContentValues().apply {
            put(COL_SESSION_ID, 1)
            put(COL_LOGGED_IN_EMAIL, email.trim().lowercase())
        }
        writableDatabase.insertWithOnConflict(
            TABLE_SESSION,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun isLoggedIn(): Boolean = getLoggedInEmail() != null

    private fun getLoggedInEmail(): String? {
        readableDatabase.rawQuery(
            "SELECT $COL_LOGGED_IN_EMAIL FROM $TABLE_SESSION WHERE $COL_SESSION_ID = 1 LIMIT 1",
            null
        ).use { cursor ->
            return if (cursor.moveToFirst()) {
                cursor.getString(0)?.takeIf { it.isNotBlank() }
            } else {
                null
            }
        }
    }

    fun getLoggedInProfile(): UserProfile {
        val email = getLoggedInEmail() ?: return UserProfile("User", "", "", "")
        return getUserByEmail(email) ?: UserProfile("User", email, "", "")
    }

    private fun getUserByEmail(email: String): UserProfile? {
        readableDatabase.rawQuery(
            """
            SELECT $COL_FULL_NAME, $COL_EMAIL, $COL_BIO, $COL_PHONE
            FROM $TABLE_USERS
            WHERE $COL_EMAIL = ?
            LIMIT 1
            """.trimIndent(),
            arrayOf(email.trim().lowercase())
        ).use { cursor ->
            return if (cursor.moveToFirst()) {
                UserProfile(
                    fullName = cursor.getString(0) ?: "User",
                    email = cursor.getString(1) ?: "",
                    bio = cursor.getString(2) ?: "",
                    phone = cursor.getString(3) ?: ""
                )
            } else {
                null
            }
        }
    }

    fun updateProfile(email: String, name: String, bio: String, phone: String): Boolean {
        val values = ContentValues().apply {
            put(COL_FULL_NAME, name.trim())
            put(COL_BIO, bio.trim())
            put(COL_PHONE, phone.trim())
        }
        val rowsUpdated = writableDatabase.update(
            TABLE_USERS,
            values,
            "$COL_EMAIL = ?",
            arrayOf(email.trim().lowercase())
        )
        return rowsUpdated > 0
    }

    fun logout() {
        writableDatabase.delete(TABLE_SESSION, "$COL_SESSION_ID = 1", null)
    }
}
