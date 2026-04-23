package com.example.ex2.dto.endereço;

import com.example.ex2.dto.funcionario.FuncionarioResumeResponse;

public record EnderecoResponse(
    Long id,
    String rua,
    String numero,
    FuncionarioResumeResponse funcionario
) {
}