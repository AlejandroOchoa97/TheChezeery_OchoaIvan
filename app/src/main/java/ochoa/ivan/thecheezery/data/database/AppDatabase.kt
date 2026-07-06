package ochoa.ivan.thecheezery.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ochoa.ivan.thecheezery.data.database.dao.ComboDao
import ochoa.ivan.thecheezery.data.database.dao.ProductComboDao
import ochoa.ivan.thecheezery.data.database.dao.ProductDao
import ochoa.ivan.thecheezery.data.database.entity.ComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductEntity

@Database(
    entities = [ProductEntity::class, ComboEntity::class, ProductComboEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun comboDao(): ComboDao
    abstract fun productComboDao(): ProductComboDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "cheezery.db"
            ).fallbackToDestructiveMigration(true).build().also { INSTANCE = it }
        }
    }
}
