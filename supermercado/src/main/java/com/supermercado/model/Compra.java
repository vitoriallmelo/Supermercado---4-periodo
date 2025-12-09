package com.supermercado.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compras")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @ManyToOne
    @JoinColumn(name = "cliente_cpf", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "funcionario_matricula", nullable = false)
    private Funcionario funcionario;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private double valorTotal;

    @Column(nullable = false)
    private boolean finalizada;

    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CompraItem> itens = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.dataHora = LocalDateTime.now();
        this.finalizada = false;
    }
}


