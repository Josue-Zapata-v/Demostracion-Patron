package com.miempresa.demostracion_patron_zapata.viewmodel

import com.miempresa.demostracion_patron_zapata.repositorio.InstructorRepository
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.miempresa.demostracion_patron_zapata.data.model.Instructor
import com.miempresa.demostracion_patron_zapata.data.db.AppDatabase
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: InstructorRepository

    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoPorHora: Double) {
        val inst = Instructor(
            apellido = apellido,
            nombre = nombre,
            horasDictadas = horas,
            pagoPorHora = pagoPorHora
        )

        viewModelScope.launch {
            repository.insert(inst)
        }
    }
}
