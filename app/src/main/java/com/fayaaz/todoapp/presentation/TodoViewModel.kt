package com.fayaaz.todoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fayaaz.todoapp.domain.model.Todo
import com.fayaaz.todoapp.domain.usecase.AddTodoUseCase
import com.fayaaz.todoapp.domain.usecase.DeleteTodoUseCase
import com.fayaaz.todoapp.domain.usecase.GetAllTodosUseCase
import com.fayaaz.todoapp.domain.usecase.ToggleTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Todo list screen.
 *
 * Survives configuration changes (screen rotation) and acts as the single
 * source of truth for UI state. All interactions flow through this class:
 * the UI sends events, the ViewModel updates state, the UI observes state.
 *
 * @property getAllTodos Use case to observe the todo list.
 * @property addTodo Use case to persist a new todo.
 * @property deleteTodo Use case to remove a todo.
 * @property toggleTodo Use case to flip the completion state of a todo.
 */
@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getAllTodos: GetAllTodosUseCase,
    private val addTodo: AddTodoUseCase,
    private val deleteTodo: DeleteTodoUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {

    // Internal mutable state not exposed directly to the UI
    private val _newTodoTitle = MutableStateFlow("")
    private val _isAddingTodo = MutableStateFlow(false)
    private val _errorMessage = MutableStateFlow<String?>(null)

    /**
     * The single observable state for the UI. Combines all state sources into
     * one [TodoUiState] object, reducing boilerplate in the Compose screens.
     */
    val uiState: StateFlow<TodoUiState> = combine(
        getAllTodos(),
        _newTodoTitle,
        _isAddingTodo,
        _errorMessage
    ) { todos, title, isAdding, error ->
        TodoUiState(
            todos = todos,
            newTodoTitle = title,
            isAddingTodo = isAdding,
            errorMessage = error
        )
    }.catch { e ->
        _errorMessage.value = "Failed to load todos: ${e.message}"
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TodoUiState()
    )

    /** Called when the user changes text in the new-todo input field. */
    fun onNewTodoTitleChange(title: String) {
        _newTodoTitle.value = title
    }

    /** Shows or hides the add-todo sheet/dialog. */
    fun setAddingTodo(isAdding: Boolean) {
        _isAddingTodo.value = isAdding
        if (!isAdding) _newTodoTitle.value = ""
    }

    /** Called when the user confirms adding a new todo. */
    fun onAddTodo() {
        val title = _newTodoTitle.value
        viewModelScope.launch {
            runCatching { addTodo(title) }
                .onSuccess { setAddingTodo(false) }
                .onFailure { _errorMessage.value = it.message }
        }
    }

    /** Called when the user taps the checkbox on a todo item. */
    fun onToggleTodo(todo: Todo) {
        viewModelScope.launch {
            runCatching { toggleTodo(todo) }
                .onFailure { _errorMessage.value = it.message }
        }
    }

    /** Called when the user deletes a todo (e.g., via swipe or delete button). */
    fun onDeleteTodo(todo: Todo) {
        viewModelScope.launch {
            runCatching { deleteTodo(todo) }
                .onFailure { _errorMessage.value = it.message }
        }
    }

    /** Clears the current error message after it has been displayed. */
    fun onErrorMessageShown() {
        _errorMessage.value = null
    }
}
