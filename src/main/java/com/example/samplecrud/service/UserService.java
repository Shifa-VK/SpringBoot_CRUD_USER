package com.example.samplecrud.service;

import com.example.samplecrud.exception.DuplicateResourceException;
import com.example.samplecrud.exception.ResourceNotFoundException;
import com.example.samplecrud.model.ApiResponse;
import com.example.samplecrud.model.User;
import com.example.samplecrud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw  new ResourceNotFoundException("Email already exists");
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
}
