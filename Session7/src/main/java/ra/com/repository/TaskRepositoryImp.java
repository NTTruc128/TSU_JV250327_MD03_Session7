package ra.com.repository;

import org.springframework.stereotype.Repository;
import ra.com.model.Task;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository

public class TaskRepositoryImp implements TaskRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Task> findAll() {
       return entityManager.createQuery("from Task", Task.class).getResultList();
    }

    @Override
    public Task findById(Long taskId) {
        return entityManager.createQuery("from Task where taskId = :id", Task.class)
                .setParameter("id", taskId).getSingleResult();
    }

    @Override
    @Transactional
    public boolean addTask(Task task) {
        try {
            entityManager.persist(task);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean updateTask(Task task) {
       try {
           entityManager.merge(task);
           return true;
       } catch (Exception e) {
           e.printStackTrace();
       }
       return false;
    }

    @Override
    @Transactional
    public boolean deleteTask(Long taskId) {
       try {
           Task task = findById(taskId);
           entityManager.remove(task);
           return true;
       } catch (Exception e) {
           e.printStackTrace();
       }
       return false;
    }
}
