package com.supermercado.controller;

import com.supermercado.model.Compra;
import com.supermercado.model.CompraItem;
import com.supermercado.service.CompraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService service;

    public CompraController(CompraService service) {
        this.service = service;
    }

    // ------------------------
    // LISTAR COMPRAS
    // ------------------------
    @GetMapping
    public List<Compra> listar() {
        return service.listar();
    }

    // ------------------------
    // BUSCAR COMPRA POR ID
    // ------------------------
    @GetMapping("/{id}")
    public Compra buscar(@PathVariable String id) {
        return service.buscar(id);
    }

    // ------------------------
    // CRIAR COMPRA
    // ------------------------
    @PostMapping
    public Compra criarCompra(@RequestBody Compra compra) {
        return service.criarCompra(compra);
    }

    // ------------------------
    // ADICIONAR ITEM
    // ------------------------
    @PostMapping("/{id}/itens")
    public Compra adicionarItem(@PathVariable String id, @RequestBody CompraItem item) {
        return service.adicionarItem(id, item);
    }

    // ------------------------
    // FINALIZAR COMPRA
    // ------------------------
    @PostMapping("/{id}/finalizar")
    public Compra finalizar(@PathVariable String id) {
        return service.finalizarCompra(id);
    }

    // ------------------------
    // TRATAMENTO DE EXCEÇÕES
    // ------------------------
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        String msg = ex.getMessage();
        if (msg.contains("não encontrada")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg);
        } else if (msg.contains("já finalizada") || msg.contains("inválidos")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(msg);
        }
    }
}


