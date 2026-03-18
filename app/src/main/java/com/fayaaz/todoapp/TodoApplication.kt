package com.fayaaz.todoapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for the Todo App.
 *
 * Annotated with [HiltAndroidApp] to trigger Hilt's code generation,
 * which sets up the dependency injection graph for the entire application.
 */
@HiltAndroidApp
class TodoApplication : Application()
