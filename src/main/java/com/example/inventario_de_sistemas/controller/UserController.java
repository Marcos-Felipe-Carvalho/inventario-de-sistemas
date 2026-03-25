package com.example.inventario_de_sistemas.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventario_de_sistemas.entity.User;
import com.example.inventario_de_sistemas.service.UserService;



@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserDto createUserDto) {
        // Lógica para criar um usuário
        var userId = userService.createUser(createUserDto);
        return ResponseEntity.created(URI.create("/api/users/" + userId.toString())).build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") String userId) {
        // Lógica para buscar um usuário por ID
        var user = userService.getUserById(userId);
       if(user.isPresent()) {
            return ResponseEntity.ok(user.get());
       } else {
            return ResponseEntity.notFound().build();
       }    
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        // Lógica para buscar todos os usuários
        var users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") String userId) {
        // Lógica para deletar um usuário por ID
        // Implementar a lógica de exclusão no serviço
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable("userId") String userId, @RequestBody UpdateUserDto updateUsetDto) {
        // Lógica para atualizar um usuário por ID
        // Implementar a lógica de atualização no serviço
        userService.updateUser(userId, updateUsetDto);
        return ResponseEntity.ok().build();
    }

}
