package com.supermercado.service;

import com.supermercado.model.Cliente;
import com.supermercado.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente buscar(String cpf) {
        return repository.findById(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public Cliente atualizar(String cpf, Cliente cliente) {
        Cliente existente = buscar(cpf); // garante que existe
        cliente.setCpf(existente.getCpf()); // mantém o CPF original
        return repository.save(cliente);
    }

    public void deletar(String cpf) {
        repository.deleteById(cpf);
    }
}


