package com.example.ex2.dto.funcionario;

import com.example.ex2.dto.endereço.EnderecoResponse;

public record FuncionarioResponse(
    Long id,
    String nome,
    EnderecoResponse endereco
) {}