package ra.com.repository;

import org.springframework.stereotype.Repository;
import ra.com.model.Product;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.List;

@Repository

public class ProductRepositoryImp implements ProductRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> findAll(Long  categoryId, String searchProductName,  String sort) {
        boolean asc = "ASC".equalsIgnoreCase(sort);

        StringBuilder sbl = new StringBuilder("from Product p where 1=1");

        if (categoryId != null) {
            sbl.append(" and p.categoryId = :categoryId");
        }

        if (searchProductName != null && !searchProductName.isEmpty()) {
            sbl.append(" and lower(p.productName) like :searchProductName");
        }

        sbl.append (" order by p.id ").append(asc ? "asc" : "desc");

        Query  query = entityManager.createQuery(sbl.toString());

        if (categoryId != null) {
            query.setParameter("categoryId", categoryId);
        }

        if (searchProductName != null && !searchProductName.isEmpty()) {
            query.setParameter("searchProductName", "%" + searchProductName.toLowerCase() + "%");
        }

        return query.getResultList();
        }

    @Override
    public Product findById(Long productId) {
        return entityManager.createQuery("from Product where productId = :id", Product.class)
                .setParameter("id", productId)
                .getSingleResult();
    }

    @Override
    @Transactional
    public boolean addProduct(Product product) {
        try {
            entityManager.persist(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean updateProduct(Product product) {
        try {
            entityManager.merge(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean deleteProduct(Long productId) {
        try {
            Product product = findById(productId);
            entityManager.remove(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean existsProduct(String productName) {
        List<Product> products = entityManager.createQuery(
                        "from Product where productName = :name", Product.class)
                .setParameter("name", productName)
                .getResultList();
        return !products.isEmpty();
    }
}
