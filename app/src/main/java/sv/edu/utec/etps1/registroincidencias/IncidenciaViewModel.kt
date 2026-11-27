package sv.edu.utec.etps1.registroincidencias

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidenciaViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).incidenciaDao()

    val incidencias: StateFlow<List<Incidencia>> = dao.listar()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var titulo by mutableStateOf("")
        private set
    var descripcion by mutableStateOf("")
        private set
    var prioridad by mutableStateOf("")
        private set
    var mensaje by mutableStateOf("")
        private set

    fun updTitulo(valor: String) {
        titulo = valor
    }

    fun updDescripcion(valor: String) {
        descripcion = valor
    }

    fun updPrioridad(valor: String) {
        prioridad = valor
    }

    fun updMensaje(newMensaje: String) {
        mensaje = newMensaje
    }

    fun guardarIncidencia() {
        if (titulo.isBlank() || descripcion.isBlank()) {
            mensaje = "Por favor ingresa un titulo y una descripcion para la incidencia."
            return
        }

        val prioridadFinal = prioridad.ifBlank { "Media" }
        val tituloGuardado = titulo.trim()
        val descripcionGuardada = descripcion.trim()

        viewModelScope.launch {
            dao.insertar(
                Incidencia(
                    titulo = tituloGuardado,
                    descripcion = descripcionGuardada,
                    prioridad = prioridadFinal
                )
            )
            titulo = ""
            descripcion = ""
            prioridad = ""
            mensaje = "Reporte guardado: $tituloGuardado [Prioridad $prioridadFinal]"
        }
    }

    fun actualizarIncidencia(item: Incidencia, nuevoTitulo: String, nuevaDescripcion: String, nuevaPrioridad: String) {
        if (nuevoTitulo.isBlank() || nuevaDescripcion.isBlank()) {
            mensaje = "Por favor ingresa un titulo y una descripcion."
            return
        }
        viewModelScope.launch {
            dao.actualizar(
                item.copy(
                    titulo = nuevoTitulo.trim(),
                    descripcion = nuevaDescripcion.trim(),
                    prioridad = nuevaPrioridad.ifBlank { "Media" }.trim()
                )
            )
            mensaje = "Incidencia actualizada."
        }
    }

    fun eliminarIncidencia(item: Incidencia) {
        viewModelScope.launch {
            dao.eliminar(item)
            mensaje = "Incidencia eliminada."
        }
    }

    fun obtenerIncidenciaPorId(id: Int): StateFlow<Incidencia?> {
        return dao.obtenerPorId(id)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = null
            )
    }
}