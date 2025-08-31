package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Task;
import ra.com.repository.TaskRepository;

import java.util.List;

@Service

public class TaskServiceImp implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task findById(Long taskId) {
        return taskRepository.findById(taskId);
    }

    @Override
    public boolean addTask(Task task) {
        return taskRepository.addTask(task);
    }

    @Override
    public boolean updateTask(Task task) {
        return taskRepository.updateTask(task);
    }

    @Override
    public boolean deleteTask(Long taskId) {
        return taskRepository.deleteTask(taskId);
    }
}
