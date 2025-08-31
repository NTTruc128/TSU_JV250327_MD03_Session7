package ra.com.repository;

import com.mysql.cj.Session;
import org.springframework.stereotype.Repository;
import ra.com.model.Category;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository

public class CategoryRepositoryImp implements CategoryRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Category> findAll() {
        List<Category> categories = entityManager.createQuery("from Category", Category.class).getResultList();
        return categories;
    }

    @Override
    @Transactional
    public boolean save(Category category) {
        try {
            entityManager.persist(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public Category findById(Long cateId) {
        return entityManager.createQuery("from Category where cateId = :id",
                        Category.class).setParameter("id", cateId).
                getSingleResult();
    }

    @Override
    @Transactional
    public boolean update(Category category) {
        try {
            entityManager.merge(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean delete(Long cateId) {
        try {
           Category category = findById(cateId);
           entityManager.remove(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}


