package Krishna.Warehouse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Krishna.Warehouse.entity.Product;
import Krishna.Warehouse.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;

    }

    public Product addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    public Product updateProduct(Product product) {
        return productRepository.updateProduct(product);

    }

    public Product deleteById(int id) {
        return productRepository.deleteById(id);
    }
    public Product findById(int id) {
        return productRepository.findById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.getAllProducts();
    }
    public List<Product> findByVendor(String vendor) {
        return productRepository.findByVendor(vendor);
    }
}
