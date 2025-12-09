package com.supermercado.service;

import com.supermercado.model.Produto;
import com.supermercado.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto buscar(String codigo) {
        return repository.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(String codigo, Produto produto) {
        Produto existente = buscar(codigo);  // garante que existe
        produto.setCodigo(existente.getCodigo()); // impede troca de código
        return repository.save(produto);
    }

    public void deletar(String codigo) {
        repository.deleteById(codigo);
    }

    public void adicionarEstoque(String codigo, int quantidade) {
        Produto produto = buscar(codigo);
        produto.adicionarEstoque(quantidade);
        repository.save(produto);
    }

    public boolean removerEstoque(String codigo, int quantidade) {
        Produto produto = buscar(codigo);
        boolean ok = produto.removerEstoque(quantidade);
        if (ok) {
            repository.save(produto);
        }
        return ok;
    }
}
