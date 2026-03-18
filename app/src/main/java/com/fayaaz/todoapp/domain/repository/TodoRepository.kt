package com.fayaaz.todoapp.domain.repository

import com.fayaaz.todoapp.domain.model.Todo
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for Todo operations.
 *
 * Defines the contract for data operations without exposing any implementation
 * details (e.g., database, network). This abstraction layer allows the domain
 * and presentation layers to remain independent of the data source.
 *
 * All operations use Kotlin [Flow] or suspend functions to enable reactive,
 * non-blocking data access.
 */
interface TodoRepository {

    /**
     * Returns a [Flow] that emits the full list of todos whenever the data changes.
     * Results are ordered by creation time, newest first.
     */
    fun getAllTodos(): Flow<List<Todo>>

    /**
     * Inserts a new todo or replaces it if a todo with the same ID already exists.
     *
     * @param todo The todo to persist.
     */
    suspend fun upsertTodo(todo: Todo)

    /**
     * Permanently deletes the given todo from the data source.
     *
     * @param todo The todo to remove.
     */
    suspend fun deleteTodo(todo: Todo)
}
