package com.example.inventario_de_sistemas.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventario_de_sistemas.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {}
