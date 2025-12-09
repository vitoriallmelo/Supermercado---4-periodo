package com.supermercado.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "compra_itens")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "compra_id")
    private Compra compra;

    // Produto relacionado
    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;

    private int quantidade;

    private double subtotal;

    public void calcularSubtotal() {
        this.subtotal = this.produto.getPreco() * this.quantidade;
    }
}

