package com.example.ex2.mapper;

import org.springframework.stereotype.Component;

import com.example.ex2.dto.funcionario.FuncionarioRequest;
import com.example.ex2.dto.funcionario.FuncionarioResponse;
import com.example.ex2.model.Funcionario;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FuncionarioMapper {

    private final EnderecoMapper enderecoMapper;

    public Funcionario toEntity(FuncionarioRequest dto) {
        return new Funcionario(dto.nome());
    }

    public FuncionarioResponse toResponse(Funcionario funcionario) {
        return new FuncionarioResponse(
            funcionario.getId(),
            funcionario.getNome(),
            funcionario.getEndereco() != null
                ? enderecoMapper.toResponse(funcionario.getEndereco())
                : null
        );
    }
}