package com.fayaaz.todoapp.domain.usecase

import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case that retrieves all todo items as a reactive stream.
 *
 * Encapsulates the single responsibility of fetching todos, shielding the
 * ViewModel from knowing which repository method to call.
 *
 * @property repository The data source abstraction injected by Hilt.
 */
class GetAllTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    /**
     * Invokes the use case.
     *
     * @return A [Flow] emitting the list of [Todo] items on every data change.
     */
    operator fun invoke(): Flow<List<Todo>> = repository.getAllTodos()
}
