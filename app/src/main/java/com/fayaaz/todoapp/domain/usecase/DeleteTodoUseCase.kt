package com.fayaaz.todoapp.domain.usecase

import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.repository.TodoRepository
import javax.inject.Inject

/**
 * Use case that permanently removes a todo item.
 *
 * @property repository The data source abstraction injected by Hilt.
 */
class DeleteTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    /**
     * Invokes the use case.
     *
     * @param todo The [Todo] to delete.
     */
    suspend operator fun invoke(todo: Todo) {
        repository.deleteTodo(todo)
    }
}
