package com.supermercado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.supermercado.model.Compra;
import com.supermercado.model.Pagamento;
import com.supermercado.service.PagamentoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PagamentoController.class)
class PagamentoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PagamentoService service;

    @Autowired
    private ObjectMapper objectMapper;


    // ---------- LISTAR ----------
    @Test
    void deveListarPagamentos() throws Exception {

        Compra compra = new Compra();
        compra.setId("C1");

        Pagamento pagamento = new Pagamento(
                "T001", compra, 150.0, "Pix"
        );

        Mockito.when(service.listar()).thenReturn(List.of(pagamento));

        mockMvc.perform(get("/pagamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idTransacao").value("T001"))
                .andExpect(jsonPath("$[0].valorPago").value(150.0))
                .andExpect(jsonPath("$[0].tipoPagamento").value("Pix"));
    }


    // ---------- BUSCAR ----------
    @Test
    void deveBuscarPagamentoPorId() throws Exception {

        Compra compra = new Compra();
        compra.setId("C10");

        Pagamento pagamento = new Pagamento(
                "TRX-10", compra, 200.0, "Cartão"
        );

        Mockito.when(service.buscar("TRX-10")).thenReturn(pagamento);

        mockMvc.perform(get("/pagamentos/TRX-10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idTransacao").value("TRX-10"))
                .andExpect(jsonPath("$.valorPago").value(200.0))
                .andExpect(jsonPath("$.tipoPagamento").value("Cartão"));
    }


    // ---------- ERRO 500 (NÃO ENCONTRADO) ----------
    @Test
    void deveRetornarErroQuandoPagamentoNaoEncontrado() throws Exception {

        Mockito.when(service.buscar("1"))
                .thenThrow(new RuntimeException("Pagamento não encontrado"));

        mockMvc.perform(get("/pagamentos/1"))
                .andExpect(status().isNotFound()) // 404 CORRETO
                .andExpect(content().string("Pagamento não encontrado"));
    }


    // ---------- REGISTRAR PAGAMENTO ----------
    @Test
    void deveRegistrarPagamento() throws Exception {

        Compra compra = new Compra();
        compra.setId("C55");

        Pagamento pagamento = new Pagamento(
                "T999",
                compra,
                300.0,
                "Dinheiro"
        );

        Mockito.when(service.registrar(any(Pagamento.class)))
                .thenReturn(pagamento);

        mockMvc.perform(
                        post("/pagamentos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(pagamento))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idTransacao").value("T999"))
                .andExpect(jsonPath("$.valorPago").value(300.0))
                .andExpect(jsonPath("$.tipoPagamento").value("Dinheiro"));
    }
}
