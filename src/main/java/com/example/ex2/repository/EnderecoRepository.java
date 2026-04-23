package com.example.ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ex2.model.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long>{
    
}
