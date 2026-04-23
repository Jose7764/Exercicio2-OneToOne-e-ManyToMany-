package com.example.ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ex2.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
    
}
