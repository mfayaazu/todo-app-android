package com.fayaaz.todoapp.domain.usecase;

import com.fayaaz.todoapp.domain.repository.TodoRepository;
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
public final class DeleteTodoUseCase_Factory implements Factory<DeleteTodoUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public DeleteTodoUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DeleteTodoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static DeleteTodoUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new DeleteTodoUseCase_Factory(repositoryProvider);
  }

  public static DeleteTodoUseCase newInstance(TodoRepository repository) {
    return new DeleteTodoUseCase(repository);
  }
}
