package com.example.ex2.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ex2.dto.endereço.EnderecoRequest;
import com.example.ex2.dto.endereço.EnderecoResponse;
import com.example.ex2.service.EnderecoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/endereco")
@RequiredArgsConstructor
public class EnderecoController {

    private final EnderecoService service;

    @PostMapping("/create")
    public ResponseEntity<EnderecoResponse> create(@RequestBody EnderecoRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @GetMapping("/listAll")
    public ResponseEntity<List<EnderecoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<EnderecoResponse> listById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EnderecoResponse> update(@PathVariable Long id, @RequestBody EnderecoRequest dto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.update(id, dto));
    }
}