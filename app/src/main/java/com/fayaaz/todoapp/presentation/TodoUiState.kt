package com.fayaaz.todoapp.presentation

import com.fayaaz.todoapp.domain.model.Todo

/**
 * Represents the state of the Todo list screen at any point in time.
 *
 * Using a single state class (rather than multiple LiveData/StateFlow fields)
 * makes state transitions explicit and easy to reason about.
 *
 * @property todos The current list of todos to display.
 * @property newTodoTitle The current text in the add-todo input field.
 * @property isAddingTodo Whether the add-todo bottom sheet/dialog is visible.
 * @property errorMessage A one-time error message to show as a snackbar, or null.
 */
data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val newTodoTitle: String = "",
    val isAddingTodo: Boolean = false,
    val errorMessage: String? = null
)
