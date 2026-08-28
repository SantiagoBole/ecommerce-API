package com.santiagobole.ecommerce_api.controller;

import com.santiagobole.ecommerce_api.model.*;
//import com.santiagobole.ecommerce_api.model.UserPatchRequest;
import com.santiagobole.ecommerce_api.service.ProductService;
import com.santiagobole.ecommerce_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final ProductService productService;

    public UserController(UserService userService, ProductService productService) {
        this.userService = userService;
        this.productService = productService;
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user){
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserDTO> getAllUsers(){
        return userService.getUsers();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @PatchMapping("/{id}")
    public User patchProduct(@PathVariable Long id, @RequestBody UserPatchRequest patch){
        return userService.patchUser(id, patch);
    }
}
