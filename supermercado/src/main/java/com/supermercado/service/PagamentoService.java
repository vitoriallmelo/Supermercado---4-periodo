package com.supermercado.service;

import com.supermercado.model.Pagamento;
import com.supermercado.repository.PagamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagamentoService {

    private final PagamentoRepository repository;

    public PagamentoService(PagamentoRepository repository) {
        this.repository = repository;
    }

    public List<Pagamento> listar() {
        return repository.findAll();
    }


    public Pagamento buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
    }

    public Pagamento registrar(Pagamento pagamento) {
        return repository.save(pagamento);
    }
}


