package com.fayaaz.todoapp.data.repository

import com.fayaaz.todoapp.data.local.TodoDao
import com.fayaaz.todoapp.data.local.TodoEntity
import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Concrete implementation of [TodoRepository] backed by a Room database.
 *
 * Handles the mapping between the data-layer [TodoEntity] and the
 * domain-layer [Todo] model, ensuring neither layer leaks into the other.
 *
 * @property dao The Room DAO injected by Hilt.
 */
class TodoRepositoryImpl @Inject constructor(
    private val dao: TodoDao
) : TodoRepository {

    /**
     * Returns a reactive stream of todos, mapping database entities to domain models.
     */
    override fun getAllTodos(): Flow<List<Todo>> {
        return dao.getAllTodos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun upsertTodo(todo: Todo) {
        dao.upsertTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        dao.deleteTodo(todo.toEntity())
    }

    // ── Mapping helpers ────────────────────────────────────────────────────────

    private fun TodoEntity.toDomain(): Todo = Todo(
        id = id,
        title = title,
        isCompleted = isCompleted,
        createdAt = createdAt
    )

    private fun Todo.toEntity(): TodoEntity = TodoEntity(
        id = id,
        title = title,
        isCompleted = isCompleted,
        createdAt = createdAt
    )
}
