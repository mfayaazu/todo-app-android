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
public final class ToggleTodoUseCase_Factory implements Factory<ToggleTodoUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public ToggleTodoUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ToggleTodoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ToggleTodoUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new ToggleTodoUseCase_Factory(repositoryProvider);
  }

  public static ToggleTodoUseCase newInstance(TodoRepository repository) {
    return new ToggleTodoUseCase(repository);
  }
}
