package com.example.todoapp

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

// One row in the database
@Entity
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val isDone: Boolean = false
)

// Database operations (CRUD)
@Dao
interface TaskDao {
    @Query("SELECT * FROM Task ORDER BY id DESC")
    fun getAll(): Flow<List<Task>>

    @Insert
    suspend fun insert(task: Task)

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)
}

@Database(entities = [Task::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            instance ?: Room.databaseBuilder(
                context.applicationContext, AppDatabase::class.java, "tasks.db"
            ).build().also { instance = it }
    }
}
