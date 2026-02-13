package service;

import model.Task;
import repository.TaskRepository;

import java.sql.SQLException;
import java.util.List;

public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() throws SQLException {
        return repository.findAll();
    }

    public boolean addTask(Task task) throws SQLException {
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Tytuł nie może być pusty");
        }
        return repository.save(task);
    }
}

