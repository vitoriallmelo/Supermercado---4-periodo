package com.supermercado.controller;

import com.supermercado.model.Produto;
import com.supermercado.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService service;

    @GetMapping
    public ResponseEntity<List<Produto>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Produto> buscar(@PathVariable String codigo) {
        return ResponseEntity.ok(service.buscar(codigo));
    }

    @PostMapping
    public ResponseEntity<Produto> salvar(@RequestBody Produto produto) {
        return ResponseEntity.ok(service.salvar(produto));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Produto> atualizar(@PathVariable String codigo, @RequestBody Produto produto) {
        return ResponseEntity.ok(service.atualizar(codigo, produto));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable String codigo) {
        service.deletar(codigo);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/{codigo}/adicionar-estoque")
    public ResponseEntity<Void> adicionarEstoque(
            @PathVariable String codigo,
            @RequestParam int quantidade
    ) {
        service.adicionarEstoque(codigo, quantidade);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{codigo}/remover-estoque")
    public ResponseEntity<Boolean> removerEstoque(
            @PathVariable String codigo,
            @RequestParam int quantidade
    ) {
        boolean sucesso = service.removerEstoque(codigo, quantidade);
        return ResponseEntity.ok(sucesso);
    }
}

