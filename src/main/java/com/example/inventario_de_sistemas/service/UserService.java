package com.example.inventario_de_sistemas.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.inventario_de_sistemas.controller.CreateUserDto;
import com.example.inventario_de_sistemas.controller.UpdateUserDto;
import com.example.inventario_de_sistemas.entity.User;
import com.example.inventario_de_sistemas.repository.UserRepository;

@Service
public class UserService {
    
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDto createUserDto) {
        // DTO -> Entity
        var entity = new User();
        entity.setFullName(createUserDto.fullName());
        entity.setEmail(createUserDto.email());
        entity.setPassword(createUserDto.password());
        entity.setRegistration(createUserDto.registration());
        entity.setActive(true);
        entity.setCreateAt(Instant.now());
        entity.setUpdateAt(Instant.now());

        var userSaved = userRepository.save(entity);
        return userSaved.getUserId();
    }

    public Optional<User> getUserById(String userId) {
        return userRepository.findById(UUID.fromString(userId));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(String userId){
        var id = UUID.fromString(userId);
        
        var userExists = userRepository.existsById(id);

        if(userExists) {
            userRepository.deleteById(id);
        }
    }

    public void updateUser(String userId, UpdateUserDto updateUserDto) {
       
        var id = UUID.fromString(userId);
        
        var userExists = userRepository.findById(id);

        if(userExists.isPresent()) {
            var user = userExists.get();

            if(updateUserDto.fullName() != null) user.setFullName(updateUserDto.fullName());
            if(updateUserDto.password() != null) user.setPassword(updateUserDto.password());
            if(updateUserDto.active() != null) user.setActive(updateUserDto.active());
            user.setUpdateAt(Instant.now());
            userRepository.save(user);
        }
    }
}
