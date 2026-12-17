package pe.edu.idat.appcoronadomijael.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblmijael")
data class Mascota(
    @PrimaryKey
    val codigo: String,
    val nombre: String,
    val tipo: String,
    val edad: Int
)
