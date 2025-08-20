// package com.examly.springapp.service;

// import com.examly.springapp.model.Product;
// import com.examly.springapp.repository.ProductRepository;
// import com.examly.springapp.exception.ResourceNotFoundException;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class ProductService {

//     private final ProductRepository repo;

//     public ProductService(ProductRepository repo) {
//         this.repo = repo;
//     }

//     public List<Product> getAllProducts() {
//         return repo.findAll();
//     }

//     public Product addProduct(Product p) {
//         return repo.save(p);
//     }

//     public Product updateProduct(Long id, Product p) {
//         Product existing = repo.findById(id)
//             .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        
//         existing.setName(p.getName());
//         existing.setCategory(p.getCategory());
//         existing.setPrice(p.getPrice());
//         existing.setQuantity(p.getQuantity());
//         existing.setLocation(p.getLocation());

//         return repo.save(existing);
//     }

//     public void deleteProduct(Long id) {
//         if (!repo.existsById(id)) {
//             throw new ResourceNotFoundException("Product not found with ID: " + id);
//         }
//         repo.deleteById(id);
//     }
// }
package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id).map(product -> {
            product.setProductName(updatedProduct.getProductName());
            product.setDescription(updatedProduct.getDescription());
            product.setCategory(updatedProduct.getCategory());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantityInStock(updatedProduct.getQuantityInStock());
            product.setLocation(updatedProduct.getLocation());
            return productRepository.save(product);
        }).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    public List<Product> searchByProductName(String productName) {
        return productRepository.findByProductNameContainingIgnoreCase(productName);
    }
}
