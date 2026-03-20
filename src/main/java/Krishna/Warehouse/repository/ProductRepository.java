package Krishna.Warehouse.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Krishna.Warehouse.entity.Product;

@Repository
public class ProductRepository {

    // in memory database
    private List<Product> products = new ArrayList<>();

    public Product addProduct(Product product) {
        products.add(product);
        return product;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found");
    }

    public Product deleteById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                products.remove(product);
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found");
    }

    public Product updateProduct(Product product) {
        for (Product p : products) {
            if (p.getId() == product.getId()) {
                p.setName(product.getName());
                p.setDescription(product.getDescription());
                p.setVendor(product.getVendor());
                p.setPrice(product.getPrice());
                p.setStock(product.getStock());
                p.setCurrency(product.getCurrency());
                p.setImage_url(product.getImage_url());
                p.setSku(product.getSku());
                return p;
            }
        }
        throw new IllegalArgumentException("Product not found");
    }

    public List<Product> findByVendor(String vendor) {
         List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getVendor().equalsIgnoreCase(vendor)) {
                    result.add(product);
            }
        }
        return result;
    }
}

// to do
// Add a product
// Get all products
// Find by ID
// Delete by ID
// Update product (price & stock)
// Find products by vendor
