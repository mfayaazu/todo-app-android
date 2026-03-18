package com.fayaaz.todoapp.data.repository;

import com.fayaaz.todoapp.data.local.TodoDao;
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
public final class TodoRepositoryImpl_Factory implements Factory<TodoRepositoryImpl> {
  private final Provider<TodoDao> daoProvider;

  public TodoRepositoryImpl_Factory(Provider<TodoDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public TodoRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static TodoRepositoryImpl_Factory create(Provider<TodoDao> daoProvider) {
    return new TodoRepositoryImpl_Factory(daoProvider);
  }

  public static TodoRepositoryImpl newInstance(TodoDao dao) {
    return new TodoRepositoryImpl(dao);
  }
}
