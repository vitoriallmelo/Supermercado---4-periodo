package com.supermercado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.supermercado.model.Produto;
import com.supermercado.service.ProdutoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProdutoController.class)
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Produto produto;

    @BeforeEach
    void setup() {
        produto = new Produto();
        produto.setCodigo("123");
        produto.setNome("Arroz");
        produto.setPreco(10.5);
        produto.setEstoque(20);
    }

    // ---------------------------------------------------------
    // TESTE - LISTAR TODOS
    // ---------------------------------------------------------
    @Test
    void deveListarProdutos() throws Exception {
        List<Produto> lista = Arrays.asList(produto);

        Mockito.when(service.listar()).thenReturn(lista);

        mockMvc.perform(get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].codigo").value("123"));
    }

    // ---------------------------------------------------------
    // TESTE - BUSCAR POR CÓDIGO
    // ---------------------------------------------------------
    @Test
    void deveBuscarProdutoPorCodigo() throws Exception {
        Mockito.when(service.buscar("123")).thenReturn(produto);

        mockMvc.perform(get("/produtos/123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Arroz"));
    }

    // ---------------------------------------------------------
    // TESTE - SALVAR PRODUTO
    // ---------------------------------------------------------
    @Test
    void deveSalvarProduto() throws Exception {
        Mockito.when(service.salvar(any(Produto.class))).thenReturn(produto);

        String json = objectMapper.writeValueAsString(produto);

        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.codigo").value("123"));
    }

    // ---------------------------------------------------------
    // TESTE – ATUALIZAR PRODUTO
    // ---------------------------------------------------------
    @Test
    void deveAtualizarProduto() throws Exception {
        produto.setPreco(12.0);

        Mockito.when(service.atualizar(eq("123"), any(Produto.class)))
                .thenReturn(produto);

        String json = objectMapper.writeValueAsString(produto);

        mockMvc.perform(put("/produtos/123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.preco").value(12.0));
    }

    // ---------------------------------------------------------
    // TESTE – DELETAR PRODUTO
    // ---------------------------------------------------------
    @Test
    void deveDeletarProduto() throws Exception {
        mockMvc.perform(delete("/produtos/123"))
                .andExpect(status().isNoContent());
    }

    // ---------------------------------------------------------
    // TESTE – ADICIONAR ESTOQUE
    // ---------------------------------------------------------
    @Test
    void deveAdicionarEstoque() throws Exception {
        mockMvc.perform(post("/produtos/123/adicionar-estoque")
                        .param("quantidade", "5"))
                .andExpect(status().isOk());
    }

    // ---------------------------------------------------------
    // TESTE – REMOVER ESTOQUE COM SUCESSO
    // ---------------------------------------------------------
    @Test
    void deveRemoverEstoqueComSucesso() throws Exception {
        Mockito.when(service.removerEstoque("123", 3)).thenReturn(true);

        mockMvc.perform(post("/produtos/123/remover-estoque")
                        .param("quantidade", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    // ---------------------------------------------------------
    // TESTE – REMOVER ESTOQUE COM FALHA
    // ---------------------------------------------------------
    @Test
    void deveFalharAoRemoverEstoque() throws Exception {
        Mockito.when(service.removerEstoque("123", 30)).thenReturn(false);

        mockMvc.perform(post("/produtos/123/remover-estoque")
                        .param("quantidade", "30"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }
}

