package com.santiagobole.ecommerce_api.service;


import com.santiagobole.ecommerce_api.model.*;
import com.santiagobole.ecommerce_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

    public User getUser(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }


    public List<UserDTO> getUsers() {
        //transform user to userDTO, can be done with foreach too
            return userRepository.findAll()
                    .stream()
                    .map(user -> new UserDTO(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getBalance()
                    ))
                    .toList();
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    public User patchUser(Long id, UserPatchRequest patch){
        User user = getUser(id);

        //getters and setter for each field, readjusting
        if (patch.getUsername() != null) {
            user.setUsername(patch.getUsername());
        }
        if (patch.getBalance() != null) {
            user.setBalance(patch.getBalance());
        }
        if (patch.getPassword() != null) {
            user.setPassword(patch.getPassword());
        }
        if (patch.getFullName() != null) {
            user.setFullName(patch.getFullName());
        }
        userRepository.save(user);
        return user;
    }
}
