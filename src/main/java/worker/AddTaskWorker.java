package worker;

import model.Task;
import service.TaskService;

import javax.swing.*;

public class AddTaskWorker extends SwingWorker<Boolean, Void> {

    private final TaskService service;
    private final Task task;

    public AddTaskWorker(TaskService service, Task task) {
        this.service = service;
        this.task = task;
    }

    @Override
    protected Boolean doInBackground() throws Exception {
        return service.addTask(task);
    }
}
