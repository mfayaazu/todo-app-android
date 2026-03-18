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
public final class GetAllTodosUseCase_Factory implements Factory<GetAllTodosUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public GetAllTodosUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetAllTodosUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetAllTodosUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new GetAllTodosUseCase_Factory(repositoryProvider);
  }

  public static GetAllTodosUseCase newInstance(TodoRepository repository) {
    return new GetAllTodosUseCase(repository);
  }
}
