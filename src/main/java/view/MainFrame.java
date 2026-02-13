package view;

import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    public JTable table;
    public JButton loadButton;
    public JButton addButton;
    public JLabel statusLabel;
    public DefaultTableModel model;

    public MainFrame() {
        setTitle("Task Manager");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        model = new DefaultTableModel(new Object[]{"ID", "Title", "Description", "Done"}, 0);
        table = new JTable(model);

        loadButton = new JButton("Wczytaj Zadania");
        addButton = new JButton("Dodaj Zadanie");
        statusLabel = new JLabel("Gotowe");

        JPanel top = new JPanel();
        top.add(loadButton);
        top.add(addButton);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    public void updateTable(List<Task> tasks) {
        model.setRowCount(0);
        for (Task t : tasks) {
            model.addRow(new Object[]{
                    t.getId(), t.getTitle(), t.getDescription(), t.isDone()
            });
        }
    }
}
