package com.taskforge.controller;

import com.taskforge.entity.Task;
import com.taskforge.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController
{
    @Autowired
    private TaskService taskService;

    @PostMapping
    public Task createTasks(@RequestBody Task task)
    {
        return taskService.createTasks(task);
    }


    @GetMapping
    public List<Task> findTasks(
            @RequestParam(required = false) String category)
    {
        if (category == null) {
            return taskService.getAllTasks();
        }
        return taskService.getTasksByCategory(category);
    }

    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id)
    {
          return taskService.completeTask(id);
    }
}
