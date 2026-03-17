package com.example.taskmanager.controller;

import com.example.taskmanager.entity.TaskEntity;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository repo;

    @PostMapping
    @ResponseBody
    public TaskEntity addTask(@RequestBody TaskEntity task) {
        task.setCreatedOn(LocalDateTime.now());
        task.setUpdatedOn(LocalDateTime.now());
        task.setUpdatedByName(task.getCreatedByName());
        task.setUpdatedById(task.getCreatedById());
        return repo.save(task);
    }

    @GetMapping
    @ResponseBody
    public List<TaskEntity> getAllTasks() {
        return repo.findAll();
    }

    @PutMapping("/{id}")
    @ResponseBody
    public TaskEntity updateTask(@PathVariable Long id, @RequestBody TaskEntity newTask) {
        TaskEntity task = repo.findById(id).orElse(null);

        if (task != null) {
            task.setTitle(newTask.getTitle());
            task.setDescription(newTask.getDescription());
            task.setDueDate(newTask.getDueDate());
            task.setStatus(newTask.getStatus());
            task.setRemarks(newTask.getRemarks());
            task.setUpdatedOn(LocalDateTime.now());
            task.setUpdatedByName(newTask.getUpdatedByName());
            task.setUpdatedById(newTask.getUpdatedById());
            return repo.save(task);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteTask(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted successfully";
    }

    @GetMapping("/{id}")
    @ResponseBody
    public TaskEntity getTaskById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @GetMapping("/search")
    @ResponseBody
    public List<TaskEntity> searchTasks(@RequestParam String keyword) {
        return repo.findByTitleContainingIgnoreCase(keyword);
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }
}