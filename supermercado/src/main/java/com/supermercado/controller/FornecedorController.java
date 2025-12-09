package com.supermercado.controller;

import com.supermercado.model.Fornecedor;
import com.supermercado.service.FornecedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fornecedores")
@RequiredArgsConstructor
public class FornecedorController {

    private final FornecedorService service;

    @GetMapping
    public ResponseEntity<List<Fornecedor>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{cnpj}")
    public ResponseEntity<Fornecedor> buscar(@PathVariable String cnpj) {
        return ResponseEntity.ok(service.buscar(cnpj));
    }

    @PostMapping
    public ResponseEntity<Fornecedor> salvar(@RequestBody Fornecedor fornecedor) {
        return ResponseEntity.ok(service.salvar(fornecedor));
    }

    @PutMapping("/{cnpj}")
    public ResponseEntity<Fornecedor> atualizar(@PathVariable String cnpj, @RequestBody Fornecedor fornecedor) {
        return ResponseEntity.ok(service.atualizar(cnpj, fornecedor));
    }

    @DeleteMapping("/{cnpj}")
    public ResponseEntity<Void> deletar(@PathVariable String cnpj) {
        service.deletar(cnpj);
        return ResponseEntity.noContent().build();
    }
}

