package ra.com.repository;

import ra.com.model.Task;

import java.util.List;

public interface TaskRepository {
    List<Task> findAll();

    Task findById(Long taskId);

    boolean addTask(Task task);

    boolean updateTask(Task task);

    boolean deleteTask(Long taskId);

}
