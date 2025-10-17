package com.miempresa.demostracion_patron_zapata.repositorio

import com.miempresa.demostracion_patron_zapata.data.dao.InstructorDao
import com.miempresa.demostracion_patron_zapata.data.model.Instructor
import kotlinx.coroutines.flow.Flow


class InstructorRepository(private val dao: InstructorDao){
    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }
    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()

}