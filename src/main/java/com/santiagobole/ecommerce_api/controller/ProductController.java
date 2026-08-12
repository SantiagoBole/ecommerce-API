package com.santiagobole.ecommerce_api.controller;

import com.santiagobole.ecommerce_api.model.Product;
import com.santiagobole.ecommerce_api.model.ProductPatchRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.santiagobole.ecommerce_api.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {

    //service integration
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping
    public Product createProduct(@Valid @RequestBody Product product){
        return productService.createProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct (@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); //
    }
    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id, @RequestBody ProductPatchRequest patch){
        return productService.patchProduct(id, patch);
    }
}
