package com.supermercado.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Representa um pagamento realizado para uma compra no supermercado.
 * Contém informações como ID da transação, a compra associada, valor pago,
 * data e hora do pagamento, e o tipo de pagamento.
 */
@Entity
@Table(name = "pagamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagamento {

    @Id
    @Column(nullable = false, unique = true, length = 36)
    private String idTransacao;

    @ManyToOne
    @JoinColumn(name = "compra_id", nullable = false)
    private Compra compra; // Relacionamento com Compra

    @Column(nullable = false)
    private double valorPago;

    @Column(nullable = false)
    private LocalDateTime dataHoraPagamento;

    @Column(nullable = false, length = 30)
    private String tipoPagamento; // Ex: "Dinheiro", "Cartão", "Pix"

    /**
     * Construtor personalizado para manter a lógica original:
     * dataHoraPagamento é definida automaticamente como agora.
     */
    public Pagamento(String idTransacao, Compra compra, double valorPago, String tipoPagamento) {
        this.idTransacao = idTransacao;
        this.compra = compra;
        this.valorPago = valorPago;
        this.tipoPagamento = tipoPagamento;
        this.dataHoraPagamento = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Pagamento [ID Transação: " + idTransacao +
                ", Compra ID: " + (compra != null ? compra.getId() : "N/A") +
                ", Valor Pago: " + valorPago +
                ", Tipo: " + tipoPagamento +
                ", Data/Hora: " + dataHoraPagamento + "]";
    }
}

