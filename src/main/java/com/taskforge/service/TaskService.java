package com.taskforge.service;

import com.taskforge.entity.Task;
import com.taskforge.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService
{
    @Autowired
    private TaskRepository taskRepository;
    public Task createTasks(Task tasks)
    {
        return taskRepository.save(tasks);
    }
    public List<Task> getAllTasks()
    {
        return taskRepository.findAll();
    }
    public List<Task> getTasksByCategory(String category) {
        return taskRepository.findByCategory(category);
    }

    public Task completeTask(long id) {

         Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setCompleted(true);

        return taskRepository.save(task);
    }
}
