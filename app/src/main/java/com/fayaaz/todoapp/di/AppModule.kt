package com.fayaaz.todoapp.di

import android.content.Context
import androidx.room.Room
import com.fayaaz.todoapp.data.local.TodoDatabase
import com.fayaaz.todoapp.data.repository.TodoRepositoryImpl
import com.fayaaz.todoapp.domain.repository.TodoRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that provides application-scoped singletons for the data layer.
 *
 * Split into two companion objects:
 * - [DatabaseModule] — provides Room database and DAO instances.
 * - [RepositoryModule] — binds the concrete implementation to the interface.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Creates and caches the Room database instance for the lifetime of the app.
     */
    @Provides
    @Singleton
    fun provideTodoDatabase(@ApplicationContext context: Context): TodoDatabase {
        return Room.databaseBuilder(
            context,
            TodoDatabase::class.java,
            TodoDatabase.DATABASE_NAME
        ).build()
    }

    /**
     * Provides the [com.fayaaz.todoapp.data.local.TodoDao] from the database singleton.
     */
    @Provides
    @Singleton
    fun provideTodoDao(database: TodoDatabase) = database.todoDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    /**
     * Binds the concrete [TodoRepositoryImpl] to the [TodoRepository] interface,
     * allowing the domain layer to depend only on the abstraction.
     */
    @Binds
    @Singleton
    abstract fun bindTodoRepository(impl: TodoRepositoryImpl): TodoRepository
}
