package com.supermercado.service;

import com.supermercado.model.Funcionario;
import com.supermercado.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public List<Funcionario> listar() {
        return repository.findAll();
    }

    public Funcionario buscar(String matricula) {
        return repository.findById(matricula)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public Funcionario salvar(Funcionario funcionario) {
        return repository.save(funcionario);
    }

    public Funcionario atualizar(String matricula, Funcionario funcionario) {
        Funcionario existente = buscar(matricula); // garante que existe
        funcionario.setMatricula(existente.getMatricula()); // evita trocar a matrícula
        return repository.save(funcionario);
    }

    public void deletar(String matricula) {
        repository.deleteById(matricula);
    }
}

