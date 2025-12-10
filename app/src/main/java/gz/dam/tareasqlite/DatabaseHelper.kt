package gz.dam.tareasqlite

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {
    companion object {
        const val DATABASE_VERSION = 1
        const val DATABASE_NAME = "SimpleDatabase.db"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(DatabaseContract.UserEntry.SQL_CREATE_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(DatabaseContract.UserEntry.SQL_DELETE_TABLE)
        onCreate(db)
    }
}