package com.example.ex2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ex2.dto.funcionario.FuncionarioRequest;
import com.example.ex2.dto.funcionario.FuncionarioResponse;
import com.example.ex2.mapper.EnderecoMapper;
import com.example.ex2.mapper.FuncionarioMapper;
import com.example.ex2.model.Endereco;
import com.example.ex2.model.Funcionario;
import com.example.ex2.repository.FuncionarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final FuncionarioMapper funcionarioMapper;
    private final EnderecoMapper enderecoMapper;

   public FuncionarioResponse create(FuncionarioRequest dto) {
        Funcionario funcionario = funcionarioMapper.toEntity(dto);
        Endereco endereco = enderecoMapper.toEntity(dto.endereco());

        funcionario.setEndereco(endereco);
        endereco.setFuncionario(funcionario);

        return funcionarioMapper.toResponse(repository.save(funcionario));
    }


    public List<FuncionarioResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(funcionarioMapper::toResponse)
                .toList();
    }

    public FuncionarioResponse listById(Long id) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("There is not Funcionario Which Id is " + id));

        return funcionarioMapper.toResponse(funcionario);
    }

    public FuncionarioResponse update(Long id, FuncionarioRequest dto) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("There is not Funcionario Which Id is " + id));

        funcionario.setNome(dto.nome());

        if (funcionario.getEndereco() != null && dto.endereco() != null) {
            funcionario.getEndereco().setRua(dto.endereco().rua());
            funcionario.getEndereco().setNumero(dto.endereco().numero());
        }

        return funcionarioMapper.toResponse(repository.save(funcionario));
    }
}