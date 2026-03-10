package com.kotlin.contactos_app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kotlin.contactos_app.data.dao.ContactoDao
import com.kotlin.contactos_app.model.Contacto

@Database(
    entities = [Contacto::class],
    version = 1
)
abstract class ContactoDatabase : RoomDatabase() {

    abstract fun contactoDao(): ContactoDao

    companion object {

        @Volatile
        private var INSTANCE: ContactoDatabase? = null

        fun getDatabase(context: Context): ContactoDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ContactoDatabase::class.java,
                    "contactos_db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}