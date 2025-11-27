package org.uca.taskmanager.service;

import org.uca.taskmanager.exception.TaskNotFoundException;
import org.uca.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    private final Map<Integer, Task> tasks = new HashMap<>();
    private int idCounter = 1;

    // CREATE
    public Task addTask(String title, String description) {
        Task t = new Task(idCounter, title, description);
        tasks.put(idCounter, t);
        idCounter++;
        return t;
    }

    // READ ALL
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    // READ single
    public Task getTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new TaskNotFoundException("Task with id " + id + " not found");
        }
        return tasks.get(id);
    }

    public boolean deleteTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new TaskNotFoundException("Task with id " + id + " not found");
        }
        return tasks.remove(id) != null;
    }
}