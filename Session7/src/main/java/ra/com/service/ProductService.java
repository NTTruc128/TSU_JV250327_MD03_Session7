package ra.com.service;

import ra.com.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll(Long categoryId, String searchProductName, String sort);

    Product findById(Long productId);

    boolean addProduct(Product product);

    boolean updateProduct(Product product);

    boolean deleteProduct(Long productId);

    boolean existsProduct(String productName);
}
