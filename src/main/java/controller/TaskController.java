package controller;

import model.Task;
import service.TaskService;
import view.MainFrame;
import worker.AddTaskWorker;
import worker.LoadTasksWorker;

import javax.swing.*;

public class TaskController {

    private final TaskService service;
    private final MainFrame view;

    public TaskController(TaskService service, MainFrame view) {
        this.service = service;
        this.view = view;

        initListeners();
    }

    private void initListeners() {

        view.loadButton.addActionListener(e -> {
            view.statusLabel.setText("Ładowanie danych...");
            view.loadButton.setEnabled(false);

            LoadTasksWorker worker = new LoadTasksWorker(service) {
                @Override
                protected void done() {
                    try {
                        var tasks = get();
                        view.updateTable(tasks);
                        view.statusLabel.setText("Gotowe. Wczytano " + tasks.size() + " zadań.");
                    } catch (Exception ex) {
                        view.statusLabel.setText("Błąd połączenia");
                    } finally {
                        view.loadButton.setEnabled(true);
                    }
                }
            };
            worker.execute();
        });

        view.addButton.addActionListener(e -> {

            String title = JOptionPane.showInputDialog("Podaj tytuł zadania:");
            if (title == null || title.isBlank()) return;

            String description = JOptionPane.showInputDialog("Podaj opis zadania:");
            if (description == null) description = "";

            Task task = new Task(title, description);

            new AddTaskWorker(service, task) {
                @Override
                protected void done() {
                    view.statusLabel.setText("Zapisano zadanie");
                    view.loadButton.doClick();
                }
            }.execute();
        });
    }
}
