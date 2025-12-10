package gz.dam.tareasqlite

import android.content.ContentValues
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("SQLite", "=== APLICACIÓN SQLITE INICIADA ===")

        dbHelper = DatabaseHelper(this)

        realizarOperacionesSQLite()
    }

    private fun realizarOperacionesSQLite() {
        Log.d("SQLite", "1. INSERT - Insertando datos...")
        insertData()

        Log.d("SQLite", "2. SELECT - Consultando datos...")
        selectData()

        Log.d("SQLite", "3. UPDATE - Actualizando datos...")
        updateData()

        Log.d("SQLite", "4. SELECT - Consultando después de actualizar...")
        selectData()

        Log.d("SQLite", "5. DELETE - Eliminando datos...")
        deleteData()

        Log.d("SQLite", "6. SELECT - Consultando después de eliminar...")
        selectData()
    }

    private fun insertData() {
        val db = dbHelper.writableDatabase

        val user1 = ContentValues().apply {
            put(DatabaseContract.UserEntry.COLUMN_NAME, "Carlos Gómez")
            put(DatabaseContract.UserEntry.COLUMN_AGE, 28)
        }

        val user2 = ContentValues().apply {
            put(DatabaseContract.UserEntry.COLUMN_NAME, "Ana López")
            put(DatabaseContract.UserEntry.COLUMN_AGE, 32)
        }

        val user3 = ContentValues().apply {
            put(DatabaseContract.UserEntry.COLUMN_NAME, "Pedro Ramírez")
            put(DatabaseContract.UserEntry.COLUMN_AGE, 25)
        }

        val id1 = db.insert(DatabaseContract.UserEntry.TABLE_NAME, null, user1)
        val id2 = db.insert(DatabaseContract.UserEntry.TABLE_NAME, null, user2)
        val id3 = db.insert(DatabaseContract.UserEntry.TABLE_NAME, null, user3)

        Log.d("SQLite", "INSERT - Datos insertados: ID1=$id1, ID2=$id2, ID3=$id3")
    }

    private fun selectData() {
        val db = dbHelper.readableDatabase

        val projection = arrayOf(
            DatabaseContract.UserEntry.COLUMN_ID,
            DatabaseContract.UserEntry.COLUMN_NAME,
            DatabaseContract.UserEntry.COLUMN_AGE
        )

        val cursor = db.query(
            DatabaseContract.UserEntry.TABLE_NAME,
            projection,
            null,
            null,
            null,
            null,
            null
        )

        var count = 0
        while (cursor.moveToNext()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_ID))
            val name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_NAME))
            val age = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseContract.UserEntry.COLUMN_AGE))

            Log.d("SQLite", "SELECT - Registro ${count + 1}: ID=$id, Nombre='$name', Edad=$age")
            count++
        }

        cursor.close()
        Log.d("SQLite", "SELECT - Total registros: $count")
    }

    private fun updateData() {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(DatabaseContract.UserEntry.COLUMN_AGE, 30)
        }

        val selection = "${DatabaseContract.UserEntry.COLUMN_NAME} = ?"
        val selectionArgs = arrayOf("Carlos Gómez")

        val count = db.update(
            DatabaseContract.UserEntry.TABLE_NAME,
            values,
            selection,
            selectionArgs
        )

        Log.d("SQLite", "UPDATE - Registros actualizados: $count")
    }

    private fun deleteData() {
        val db = dbHelper.writableDatabase

        val selection = "${DatabaseContract.UserEntry.COLUMN_AGE} < ?"
        val selectionArgs = arrayOf("30")

        val deletedRows = db.delete(
            DatabaseContract.UserEntry.TABLE_NAME,
            selection,
            selectionArgs
        )

        Log.d("SQLite", "DELETE - Registros eliminados: $deletedRows")
    }

    override fun onDestroy() {
        dbHelper.close()
        Log.d("SQLite", "=== BASE DE DATOS CERRADA ===")
        super.onDestroy()
    }
}