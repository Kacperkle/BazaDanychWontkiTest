import model.Task;
import org.junit.jupiter.api.Test;
import repository.TaskRepository;
import service.TaskService;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskTest {

    @Test
    void shouldCreateTaskCorrectly() {
        Task t = new Task(1, "Test", "Desc", false);

        assertEquals(1, t.getId());
        assertEquals("Test", t.getTitle());
        assertEquals("Desc", t.getDescription());
        assertFalse(t.isDone());
    }

    @Test
    void shouldCreateTaskWithDefaultValues() {
        Task t = new Task("Title", "Desc");

        assertEquals(0, t.getId());
        assertEquals("Title", t.getTitle());
        assertEquals("Desc", t.getDescription());
        assertFalse(t.isDone());
    }
}

class TaskServiceTest {

    @Test
    void shouldRejectEmptyTitle() {
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        Task invalid = new Task("", "desc");

        assertThrows(IllegalArgumentException.class, () ->
                service.addTask(invalid)
        );
    }

    @Test
    void shouldCallRepositorySave() throws SQLException {
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        Task task = new Task("Test", "desc");

        when(repo.save(any())).thenReturn(true);

        service.addTask(task);

        verify(repo).save(any());
    }

    @Test
    void shouldThrowWhenRepositoryFails() throws SQLException {
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        Task task = new Task("Test", "desc");

        when(repo.save(any())).thenThrow(new SQLException());

        assertThrows(SQLException.class, () ->
                service.addTask(task)
        );
    }
}

class SimpleControllerTest {

    @Test
    void controllerShouldCallService() throws SQLException {
        TaskService service = mock(TaskService.class);
        SimpleController controller = new SimpleController(service);

        controller.addTask("Test", "desc");

        verify(service).addTask(any());
    }

    @Test
    void controllerShouldHandleDbError() throws SQLException {
        TaskService service = mock(TaskService.class);
        SimpleController controller = new SimpleController(service);

        doThrow(new SQLException()).when(service).addTask(any());

        String result = controller.addTask("Test", "desc");

        assertEquals("DB_ERROR", result);
    }

    @Test
    void controllerShouldHandleInvalidTask() throws SQLException {
        TaskService service = mock(TaskService.class);
        SimpleController controller = new SimpleController(service);

        doThrow(new IllegalArgumentException()).when(service).addTask(any());

        String result = controller.addTask("A", "desc");

        assertEquals("INVALID", result);
    }
}

public class SimpleController {

    private final TaskService service;

    public SimpleController(TaskService service) {
        this.service = service;
    }

    public String addTask(String title, String desc) {
        try {
            service.addTask(new Task(title, desc));
            return "OK";
        } catch (IllegalArgumentException e) {
            return "INVALID";
        } catch (SQLException e) {
            return "DB_ERROR";
        }
    }
}
