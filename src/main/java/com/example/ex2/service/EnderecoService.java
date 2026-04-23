package com.example.ex2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ex2.dto.endereço.*;
import com.example.ex2.mapper.EnderecoMapper;
import com.example.ex2.model.Endereco;
import com.example.ex2.repository.EnderecoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final EnderecoRepository repository;
    private final EnderecoMapper mapper;

    public EnderecoResponse create(EnderecoRequest dto) {
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public List<EnderecoResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public EnderecoResponse listById(Long id) {
        Endereco endereco = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("There is not Funcionario Which Id is " + id));

        return mapper.toResponse(endereco);
    }

    public EnderecoResponse update(Long id, EnderecoRequest dto) {
        Endereco endereco = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("There is not Funcionario Which Id is " + id));

        endereco.setRua(dto.rua());
        endereco.setNumero(dto.numero());

        return mapper.toResponse(repository.save(endereco));
    }
}