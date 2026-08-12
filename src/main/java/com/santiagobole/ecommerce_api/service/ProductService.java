package com.santiagobole.ecommerce_api.service;

import com.santiagobole.ecommerce_api.model.Product;
import com.santiagobole.ecommerce_api.model.ProductPatchRequest;
import org.springframework.stereotype.Service;
import com.santiagobole.ecommerce_api.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    //Instance of the Repository
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Product getProduct(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    public Product patchProduct(Long id, ProductPatchRequest patch){
        Product product = getProduct(id);

        //getters and setter for each field, readjusting
        if (patch.getName() != null) {
            product.setName(patch.getName());
        }
        if (patch.getDescription() != null) {
            product.setDescription(patch.getDescription());
        }
        if (patch.getPrice() != null) {
            product.setPrice(patch.getPrice());
        }
        if (patch.getCategory() != null) {
            product.setCategory(patch.getCategory());
        }
        if (patch.getStock() != null) {
            product.setStock(patch.getStock());
        }

        productRepository.save(product);

        return product;
    }
}
