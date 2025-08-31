package ra.com.repository;

import ra.com.model.Category;

import java.util.List;

public interface CategoryRepository {
    List<Category> findAll();

    boolean save(Category category);

    Category findById(Long cateId);

    boolean update(Category category);

    boolean delete(Long cateId);
}
