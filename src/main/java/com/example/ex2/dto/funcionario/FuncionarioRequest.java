package com.example.ex2.dto.funcionario;

import com.example.ex2.dto.endereço.EnderecoRequest;

public record FuncionarioRequest(
    String nome,
    EnderecoRequest endereco
) {
    
}