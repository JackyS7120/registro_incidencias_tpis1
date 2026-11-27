package sv.edu.utec.etps1.registroincidencias

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IncidenciaDao {
    @Insert
    suspend fun insertar(incidencia: Incidencia)

    @Update
    suspend fun actualizar(item: Incidencia)

    @Delete
    suspend fun eliminar(item: Incidencia)

    @Query("SELECT * FROM Incidencia ORDER BY id DESC")
    fun listar(): Flow<List<Incidencia>>

    @Query("SELECT * FROM Incidencia WHERE id = :id LIMIT 1")
    fun obtenerPorId(id: Int): Flow<Incidencia?>
}