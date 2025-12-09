package com.supermercado.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Representa um fornecedor de produtos para o supermercado.
 * Contém informações como CNPJ, razão social, nome fantasia e contato.
 */
@Entity
@Table(name = "fornecedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fornecedor {

    @Id
    @Column(nullable = false, unique = true, length = 20)
    private String cnpj;

    @Column(nullable = false, length = 150)
    private String razaoSocial;

    @Column(nullable = false, length = 100)
    private String nomeFantasia;

    @Column(length = 100)
    private String contato;

    /**
     * Retorna uma representação em String do objeto Fornecedor.
     */
    @Override
    public String toString() {
        return "Fornecedor [CNPJ: " + cnpj +
                ", Nome Fantasia: " + nomeFantasia +
                ", Contato: " + contato + "]";
    }
}

