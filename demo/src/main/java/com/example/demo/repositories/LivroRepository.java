package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.LivroModel;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {

}