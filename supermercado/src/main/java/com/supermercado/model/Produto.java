package com.supermercado.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produtos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

    @Id
    @Column(length = 50)
    private String codigo; // Código do produto (único, usado como ID)

    private String nome;

    private double preco;

    private int estoque;

    @ManyToOne
    @JoinColumn(name = "fornecedor_cnpj") // FK para fornecedor
    private Fornecedor fornecedor;

    /**
     * Adiciona uma quantidade específica ao estoque do produto.
     *
     * @param quantidade A quantidade a ser adicionada. Deve ser um valor positivo.
     */
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.estoque += quantidade;
        }
    }

    /**
     * Remove uma quantidade específica do estoque do produto, se houver estoque suficiente.
     *
     * @param quantidade A quantidade a ser removida. Deve ser um valor positivo.
     * @return true se a remoção for bem-sucedida, false caso contrário.
     */
    public boolean removerEstoque(int quantidade) {
        if (quantidade > 0 && this.estoque >= quantidade) {
            this.estoque -= quantidade;
            return true;
        }
        return false;
    }
}
