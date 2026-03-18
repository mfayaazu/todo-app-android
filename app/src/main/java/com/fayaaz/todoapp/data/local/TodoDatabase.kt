package com.fayaaz.todoapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Room database for the Todo application.
 *
 * Declares all entities and the current schema version. When the schema changes,
 * increment [version] and provide a [androidx.room.migration.Migration].
 *
 * A singleton instance is provided via Hilt — see [com.fayaaz.todoapp.di.AppModule].
 */
@Database(
    entities = [TodoEntity::class],
    version = 1,
    exportSchema = true
)
abstract class TodoDatabase : RoomDatabase() {

    /** Provides access to todo-related database operations. */
    abstract fun todoDao(): TodoDao

    companion object {
        /** The SQLite database file name on device storage. */
        const val DATABASE_NAME = "todo_database"
    }
}
