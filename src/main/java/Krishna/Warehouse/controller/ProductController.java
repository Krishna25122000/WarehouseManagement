package Krishna.Warehouse.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Krishna.Warehouse.service.ProductService;
import Krishna.Warehouse.entity.Product;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(Product product) {
        return ResponseEntity.ok(productService.addProduct(product));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Product> deleteProduct(int id) {
        return ResponseEntity.ok(productService.deleteById(id));
    }

    @GetMapping("/vendor/{vendor}")
    public ResponseEntity<List<Product>> getProductsByVendor(String vendor) {
        return ResponseEntity.ok(productService.findByVendor(vendor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(int id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(Product product) {
        return ResponseEntity.ok(productService.updateProduct(product));
    }
    

}
