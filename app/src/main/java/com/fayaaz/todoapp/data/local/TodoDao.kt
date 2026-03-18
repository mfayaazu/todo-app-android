package com.fayaaz.todoapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for todo database operations.
 *
 * Room generates the implementation of these methods at compile time.
 * All methods use Kotlin coroutines or [Flow] for non-blocking execution.
 */
@Dao
interface TodoDao {

    /**
     * Inserts a new todo or replaces the existing one if the primary key matches.
     * This single method handles both create and update operations.
     *
     * @param entity The [TodoEntity] to insert or update.
     */
    @Upsert
    suspend fun upsertTodo(entity: TodoEntity)

    /**
     * Deletes a todo by matching its primary key.
     *
     * @param entity The [TodoEntity] to delete.
     */
    @Delete
    suspend fun deleteTodo(entity: TodoEntity)

    /**
     * Returns all todos as a reactive [Flow], ordered newest-first.
     * Room automatically re-emits when the underlying data changes.
     */
    @Query("SELECT * FROM todos ORDER BY createdAt DESC")
    fun getAllTodos(): Flow<List<TodoEntity>>
}
