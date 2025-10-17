package com.miempresa.demostracion_patron_zapata.data.db

import androidx.room.Database
import com.miempresa.demostracion_patron_zapata.data.dao.InstructorDao
import com.miempresa.demostracion_patron_zapata.data.model.Instructor
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Room


@Database(entities = [Instructor::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun instructorDao(): InstructorDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(context.applicationContext,
                AppDatabase::class.java, "semanacrud_basico.db")
                .fallbackToDestructiveMigration()
                .build()
    }
}