package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.LivroModel;
import org.springframework.security.core.userdetails.UserDetails;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {

    UserDetails findByLogin(String role);

}