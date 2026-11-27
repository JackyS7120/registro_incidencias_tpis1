package sv.edu.utec.etps1.registroincidencias

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Incidencia(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val prioridad: String
)