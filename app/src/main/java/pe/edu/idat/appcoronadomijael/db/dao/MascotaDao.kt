package pe.edu.idat.appcoronadomijael.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import pe.edu.idat.appcoronadomijael.db.entity.Mascota

@Dao
interface MascotaDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    fun insertar(mascota: Mascota)

    @Query("SELECT COUNT(*) FROM tblmijael WHERE codigo = :codigo")
    fun existeCodigo(codigo: String): Int

    @Query("SELECT * FROM tblmijael")
    fun listarMascotas(): LiveData<List<Mascota>>
}
