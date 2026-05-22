package org.example.service;


import org.example.model.Product;
import org.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> getAllProduct(){
        return productRepository.findAllByOrderByProductNameAsc();
    }

    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    public Product getProductById(int id){
        return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
    }

    public void deleteProduct(int id){
        productRepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return productRepository.findByProductNameContainingIgnoreCaseOrderByProductNameAsc(keyword);
        }
        return getAllProduct();
    }

}
