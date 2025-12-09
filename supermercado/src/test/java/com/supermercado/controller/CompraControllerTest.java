package com.supermercado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.supermercado.model.Compra;
import com.supermercado.model.CompraItem;
import com.supermercado.service.CompraService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CompraController.class)
public class CompraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CompraService service;

    @Autowired
    private ObjectMapper objectMapper;

    // ------------------------
    // GET /compras
    // ------------------------
    @Test
    void deveListarCompras() throws Exception {
        Compra compra = new Compra();
        compra.setId("1");

        Mockito.when(service.listar()).thenReturn(Collections.singletonList(compra));

        mockMvc.perform(get("/compras"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("1"));
    }

    // ------------------------
    // GET /compras/{id}
    // ------------------------
    @Test
    void deveBuscarCompraPorId() throws Exception {
        Compra compra = new Compra();
        compra.setId("1");

        Mockito.when(service.buscar("1")).thenReturn(compra);

        mockMvc.perform(get("/compras/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"));
    }

    @Test
    void deveRetornar404QuandoCompraNaoEncontrada() throws Exception {
        Mockito.when(service.buscar("999"))
                .thenThrow(new RuntimeException("Compra não encontrada"));

        mockMvc.perform(get("/compras/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Compra não encontrada"));
    }

    // ------------------------
    // POST /compras
    // ------------------------
    @Test
    void deveCriarCompra() throws Exception {
        Compra compra = new Compra();
        compra.setId("1");

        Mockito.when(service.criarCompra(Mockito.any(Compra.class))).thenReturn(compra);

        mockMvc.perform(post("/compras")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(compra)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"));
    }

    @Test
    void deveRetornarErroAoCriarCompraInvalida() throws Exception {
        Mockito.when(service.criarCompra(Mockito.any()))
                .thenThrow(new RuntimeException("Dados inválidos"));

        mockMvc.perform(post("/compras")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}")) // corpo inválido
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Dados inválidos"));
    }

    // ------------------------
    // POST /compras/{id}/itens
    // ------------------------
    @Test
    void deveAdicionarItemNaCompra() throws Exception {
        CompraItem item = new CompraItem();
        item.setQuantidade(2);

        Compra compra = new Compra();
        compra.setId("1");

        Mockito.when(service.adicionarItem(Mockito.eq("1"), Mockito.any(CompraItem.class)))
                .thenReturn(compra);

        mockMvc.perform(post("/compras/1/itens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"));
    }

    @Test
    void deveRetornar404AoAdicionarItemEmCompraInexistente() throws Exception {
        CompraItem item = new CompraItem();
        item.setQuantidade(1);

        Mockito.when(service.adicionarItem(Mockito.eq("999"), Mockito.any()))
                .thenThrow(new RuntimeException("Compra não encontrada"));

        mockMvc.perform(post("/compras/999/itens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Compra não encontrada"));
    }

    // ------------------------
    // POST /compras/{id}/finalizar
    // ------------------------
    @Test
    void deveFinalizarCompra() throws Exception {
        Compra compra = new Compra();
        compra.setId("1");
        compra.setFinalizada(true);

        Mockito.when(service.finalizarCompra("1")).thenReturn(compra);

        mockMvc.perform(post("/compras/1/finalizar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.finalizada").value(true));
    }

    @Test
    void deveRetornar404AoFinalizarCompraInexistente() throws Exception {
        Mockito.when(service.finalizarCompra("999"))
                .thenThrow(new RuntimeException("Compra não encontrada"));

        mockMvc.perform(post("/compras/999/finalizar"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Compra não encontrada"));
    }

    @Test
    void deveRetornar400AoFinalizarCompraJaFinalizada() throws Exception {
        Mockito.when(service.finalizarCompra("123"))
                .thenThrow(new RuntimeException("Compra já finalizada"));

        mockMvc.perform(post("/compras/123/finalizar"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Compra já finalizada"));
    }
}
