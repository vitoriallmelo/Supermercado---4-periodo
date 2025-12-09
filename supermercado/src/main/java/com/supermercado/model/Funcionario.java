package com.supermercado.model;


import jakarta.persistence.*;
import lombok.*;

/**
 * Representa um funcionário do supermercado.
 * Contém informações como matrícula, nome, cargo e salário.
 */
@Entity
@Table(name = "funcionarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Funcionario {

    @Id
    @Column(nullable = false, unique = true, length = 20)
    private String matricula;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 50)
    private String cargo;

    @Column(nullable = false)
    private double salario;

    /**
     * Representação em String do objeto Funcionario.
     */
    @Override
    public String toString() {
        return "Funcionário [Matrícula: " + matricula +
                ", Nome: " + nome +
                ", Cargo: " + cargo +
                ", Salário: " + salario + "]";
    }
}
