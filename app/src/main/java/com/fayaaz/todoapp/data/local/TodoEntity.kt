package com.fayaaz.todoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room database entity representing a todo item row in the SQLite table.
 *
 * This is a data-layer concern only. The presentation and domain layers use
 * [com.fayaaz.todoapp.domain.model.Todo] instead, keeping the architecture clean.
 *
 * @property id Auto-generated primary key.
 * @property title The text content of the task.
 * @property isCompleted Whether the task is done.
 * @property createdAt Epoch milliseconds when the task was created.
 */
@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val isCompleted: Boolean,
    val createdAt: Long
)
