package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Product;
import ra.com.repository.ProductRepository;

import java.util.List;
@Service
public class ProductServiceImp implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> findAll(Long categoryId, String searchProductName, String sort) {
        return productRepository.findAll(categoryId, searchProductName, sort);
    }

    @Override
    public Product findById(Long productId) {
        return productRepository.findById(productId);
    }

    @Override
    public boolean addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        return productRepository.updateProduct(product);
    }

    @Override
    public boolean deleteProduct(Long productId) {
        return productRepository.deleteProduct(productId);
    }

    @Override
    public boolean existsProduct(String productName) {
        return productRepository.existsProduct(productName);
    }
}
