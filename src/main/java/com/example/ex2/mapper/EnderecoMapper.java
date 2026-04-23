package com.example.ex2.mapper;

import org.springframework.stereotype.Component;

import com.example.ex2.dto.endereço.EnderecoRequest;
import com.example.ex2.dto.endereço.EnderecoResponse;
import com.example.ex2.dto.funcionario.FuncionarioResumeResponse;
import com.example.ex2.model.Endereco;

@Component
public class EnderecoMapper {

    public Endereco toEntity(EnderecoRequest dto) {
        return new Endereco(dto.rua(), dto.numero());
    }

    public EnderecoResponse toResponse(Endereco endereco) {
        return new EnderecoResponse(
            endereco.getId(),
            endereco.getRua(),
            endereco.getNumero(),
            endereco.getFuncionario() != null
                ? new FuncionarioResumeResponse(
                    endereco.getFuncionario().getId(),
                    endereco.getFuncionario().getNome()
                )
                : null
        );
    }
}