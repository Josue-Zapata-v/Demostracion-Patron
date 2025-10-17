package com.miempresa.demostracion_patron_zapata.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.miempresa.demostracion_patron_zapata.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {
    @Insert
    suspend fun insert(instructor : Instructor) : Long

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")

    fun getAllInstructors() : Flow<List<Instructor>>

}
