package pe.edu.idat.appcoronadomijael.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import pe.edu.idat.appcoronadomijael.db.dao.MascotaDao
import pe.edu.idat.appcoronadomijael.db.entity.Mascota

@Database(entities = [Mascota::class], version = 1, exportSchema = false)
abstract class MascotaRoomDatabase : RoomDatabase() {

    abstract fun mascotaDao(): MascotaDao

    companion object {
        @Volatile
        private var INSTANCE: MascotaRoomDatabase? = null

        fun getDatabase(context: Context): MascotaRoomDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MascotaRoomDatabase::class.java,
                    "bdSM71732751"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
