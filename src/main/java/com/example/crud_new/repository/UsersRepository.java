package com.example.crud_new.repository;

import com.example.crud_new.models.Users;
import com.example.crud_new.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, Long> {
    Users findByName(String name);
    Users findByEmailAndPassword(String email, String password);
}