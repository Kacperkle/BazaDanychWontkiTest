import controller.TaskController;
import repository.TaskRepository;
import service.TaskService;
import view.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskRepository repo = new TaskRepository();
            TaskService service = new TaskService(repo);
            MainFrame frame = new MainFrame();
            new TaskController(service, frame);
            frame.setVisible(true);
        });
    }
}