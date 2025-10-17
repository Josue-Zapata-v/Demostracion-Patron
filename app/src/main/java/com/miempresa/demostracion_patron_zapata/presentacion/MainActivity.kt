package com.miempresa.demostracion_patron_zapata.presentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.miempresa.demostracion_patron_zapata.presentacion.screens.InstructorFormScreen
import com.miempresa.demostracion_patron_zapata.presentacion.screens.InstructorListScreen
import com.miempresa.demostracion_patron_zapata.viewmodel.InstructorViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: InstructorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        InstructorFormScreen(
                            onSave = { apellido, nombre, horas, pago ->
                                viewModel.insertInstructor(apellido, nombre, horas, pago)
                            }
                        )
                        InstructorListScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}
