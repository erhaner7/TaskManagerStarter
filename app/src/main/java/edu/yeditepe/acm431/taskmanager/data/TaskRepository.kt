
package edu.yeditepe.acm431.taskmanager.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskRepository {

    private val initialTasks = listOf(
        Task(1, "Review Kotlin", "Revise data classes, collections, and null safety."),
        Task(2, "Practice Compose", "Build a screen using composable functions."),
        Task(3, "Read about Flow", "Review asynchronous data streams.")
    )

    private val _tasks = MutableStateFlow(initialTasks)

    // Q4-1: Observe tasks
    fun observeTasks(): Flow<List<Task>> {
        return _tasks.asStateFlow()
    }

    // Q3-1: Add task
    suspend fun addTask(title: String) {
        val newTask = Task(
            id = (_tasks.value.maxOfOrNull { it.id } ?: 0) + 1,
            title = title,
            description = "No descrıption provided"
        )

        _tasks.value += newTask
    }

    // Q3-2: Update task completion
    suspend fun updateTaskCompletion(taskId: Int, isCompleted: Boolean) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = isCompleted)
            } else {
                task
            }
        }
    }
}
