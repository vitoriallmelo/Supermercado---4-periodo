package com.supermercado.service;

import com.supermercado.model.Fornecedor;
import com.supermercado.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {

    private final FornecedorRepository repository;

    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    public List<Fornecedor> listar() {
        return repository.findAll();
    }

    public Fornecedor buscar(String cnpj) {
        return repository.findById(cnpj)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
    }

    public Fornecedor salvar(Fornecedor fornecedor) {
        return repository.save(fornecedor);
    }

    public Fornecedor atualizar(String cnpj, Fornecedor fornecedor) {
        Fornecedor existente = buscar(cnpj); // garante que existe
        fornecedor.setCnpj(existente.getCnpj()); // mantém o CNPJ original
        return repository.save(fornecedor);
    }

    public void deletar(String cnpj) {
        repository.deleteById(cnpj);
    }
}

