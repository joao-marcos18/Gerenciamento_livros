package com.example.demo.services;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.models.LivroModel;
import com.example.demo.repositories.LivroRepository;

@Service
public class LivroService implements UserDetailsService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public LivroModel criarLivro(LivroModel livro) {
        return livroRepository.save(livro);
    }

    public List<LivroModel> listarLivros() {
        return livroRepository.findAll();
    }

    public LivroModel buscarPorId(Long id) {
        return livroRepository.findById(id).orElse(null);
    }

    public void deletarLivro(Long id) {
        livroRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return livroRepository.findByLogin(login);
    }
}