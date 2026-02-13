package worker;

import model.Task;
import service.TaskService;

import javax.swing.*;
import java.util.List;

public class LoadTasksWorker extends SwingWorker<List<Task>, Void> {

    private final TaskService service;

    public LoadTasksWorker(TaskService service) {
        this.service = service;
    }

    @Override
    protected List<Task> doInBackground() throws Exception {
        Thread.sleep(4000);
        return service.getAllTasks();
    }
}
