package com.fayaaz.todoapp.domain.usecase

import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.repository.TodoRepository
import javax.inject.Inject

/**
 * Use case that persists a new todo item.
 *
 * Validates that the title is not blank before delegating to the repository,
 * keeping business rules out of the ViewModel.
 *
 * @property repository The data source abstraction injected by Hilt.
 */
class AddTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    /**
     * Invokes the use case.
     *
     * @param title The text content of the new todo. Must be non-blank.
     * @throws IllegalArgumentException if [title] is blank.
     */
    suspend operator fun invoke(title: String) {
        require(title.isNotBlank()) { "Todo title cannot be blank." }
        repository.upsertTodo(Todo(title = title.trim()))
    }
}
