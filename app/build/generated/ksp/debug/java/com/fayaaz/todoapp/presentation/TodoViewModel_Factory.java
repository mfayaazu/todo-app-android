package com.fayaaz.todoapp.presentation;

import com.fayaaz.todoapp.domain.usecase.AddTodoUseCase;
import com.fayaaz.todoapp.domain.usecase.DeleteTodoUseCase;
import com.fayaaz.todoapp.domain.usecase.GetAllTodosUseCase;
import com.fayaaz.todoapp.domain.usecase.ToggleTodoUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class TodoViewModel_Factory implements Factory<TodoViewModel> {
  private final Provider<GetAllTodosUseCase> getAllTodosProvider;

  private final Provider<AddTodoUseCase> addTodoProvider;

  private final Provider<DeleteTodoUseCase> deleteTodoProvider;

  private final Provider<ToggleTodoUseCase> toggleTodoProvider;

  public TodoViewModel_Factory(Provider<GetAllTodosUseCase> getAllTodosProvider,
      Provider<AddTodoUseCase> addTodoProvider, Provider<DeleteTodoUseCase> deleteTodoProvider,
      Provider<ToggleTodoUseCase> toggleTodoProvider) {
    this.getAllTodosProvider = getAllTodosProvider;
    this.addTodoProvider = addTodoProvider;
    this.deleteTodoProvider = deleteTodoProvider;
    this.toggleTodoProvider = toggleTodoProvider;
  }

  @Override
  public TodoViewModel get() {
    return newInstance(getAllTodosProvider.get(), addTodoProvider.get(), deleteTodoProvider.get(), toggleTodoProvider.get());
  }

  public static TodoViewModel_Factory create(Provider<GetAllTodosUseCase> getAllTodosProvider,
      Provider<AddTodoUseCase> addTodoProvider, Provider<DeleteTodoUseCase> deleteTodoProvider,
      Provider<ToggleTodoUseCase> toggleTodoProvider) {
    return new TodoViewModel_Factory(getAllTodosProvider, addTodoProvider, deleteTodoProvider, toggleTodoProvider);
  }

  public static TodoViewModel newInstance(GetAllTodosUseCase getAllTodos, AddTodoUseCase addTodo,
      DeleteTodoUseCase deleteTodo, ToggleTodoUseCase toggleTodo) {
    return new TodoViewModel(getAllTodos, addTodo, deleteTodo, toggleTodo);
  }
}
