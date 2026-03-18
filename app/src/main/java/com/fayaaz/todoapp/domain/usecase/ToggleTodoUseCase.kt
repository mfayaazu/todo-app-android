package com.fayaaz.todoapp.domain.usecase

import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.repository.TodoRepository
import javax.inject.Inject

/**
 * Use case that toggles the completion state of a todo item.
 *
 * Using a use case here encapsulates the toggle logic so it can be
 * easily unit-tested without any UI or database dependencies.
 *
 * @property repository The data source abstraction injected by Hilt.
 */
class ToggleTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    /**
     * Invokes the use case, flipping the [Todo.isCompleted] flag.
     *
     * @param todo The [Todo] whose completion state should be toggled.
     */
    suspend operator fun invoke(todo: Todo) {
        repository.upsertTodo(todo.copy(isCompleted = !todo.isCompleted))
    }
}
