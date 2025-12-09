package com.supermercado.controller;

import com.supermercado.model.Funcionario;
import com.supermercado.service.FuncionarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService service;

    @GetMapping
    public ResponseEntity<List<Funcionario>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<Funcionario> buscar(@PathVariable String matricula) {
        return ResponseEntity.ok(service.buscar(matricula));
    }

    @PostMapping
    public ResponseEntity<Funcionario> salvar(@RequestBody Funcionario funcionario) {
        return ResponseEntity.ok(service.salvar(funcionario));
    }

    @PutMapping("/{matricula}")
    public ResponseEntity<Funcionario> atualizar(@PathVariable String matricula, @RequestBody Funcionario funcionario) {
        return ResponseEntity.ok(service.atualizar(matricula, funcionario));
    }

    @DeleteMapping("/{matricula}")
    public ResponseEntity<Void> deletar(@PathVariable String matricula) {
        service.deletar(matricula);
        return ResponseEntity.noContent().build();
    }
}

