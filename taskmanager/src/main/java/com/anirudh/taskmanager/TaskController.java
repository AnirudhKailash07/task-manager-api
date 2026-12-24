package com.anirudh.taskmanager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private List <Task> list = new ArrayList<>();
    private Long nextId = 1L;

    // Adding a task
    @PostMapping
    public Task addTask(@RequestBody Task task) {
        task.setId(nextId);
        nextId++;
        task.setCreatedAt(LocalDateTime.now());
        list.add(task);
        return task;
    }

    // Getting all the tasks which are completed.
    @GetMapping("/completed")
    public List<Task> getCompletedTasks() {
        List<Task> completedTask = new ArrayList<>();

        for(Task t : list) {
            if(Boolean.TRUE.equals(t.getCompleted())) {
                completedTask.add(t);
            }
        }
        return completedTask;
    }

    // Get task by id
    @GetMapping("/{id}")
    public Task gettaskbyid(@PathVariable Long id) {
        for(Task t : list) {
            if(t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updated) {
        for(Task t : list) {
            if(t.getId().equals(id)) {
                t.setTitle(updated.getTitle());
                t.setDescription((updated.getDescription()));
                t.setPriority(updated.getPriority());
                return t;
            }
        }
        return null;
    }
    @PatchMapping("/{id}")
    public Task completedstatus(@PathVariable Long id, @RequestBody Task complete) {
        for(Task t : list) {
            if(t.getId().equals(id)) {
                t.setCompleted(complete.getCompleted());
                return t;
            }
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public Task deleteTask (@PathVariable Long id) {
        for(Task t : list) {
            if(t.getId().equals(id)) {
                list.remove(t);
                return t;
            }
        }
        return null;
    }
    // get all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return list;
    }





}
