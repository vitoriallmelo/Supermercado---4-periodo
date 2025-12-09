package com.supermercado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.supermercado.model.Cliente;
import com.supermercado.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClienteService service;

    @Autowired
    private ObjectMapper objectMapper;

    // ---------- TC001 - Listar todos os clientes ----------
    @Test
    void deveListarTodosClientes() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setCpf("12345678900");
        cliente.setNome("Maria");

        Mockito.when(service.listar()).thenReturn(List.of(cliente));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cpf").value("12345678900"))
                .andExpect(jsonPath("$[0].nome").value("Maria"));
    }

    // ---------- TC002 - Buscar cliente por CPF válido ----------
    @Test
    void deveBuscarClientePorCpfValido() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setCpf("12345678900");
        cliente.setNome("João");

        Mockito.when(service.buscar("12345678900")).thenReturn(cliente);

        mockMvc.perform(get("/clientes/12345678900"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cpf").value("12345678900"))
                .andExpect(jsonPath("$.nome").value("João"));
    }

    // ---------- TC003 - Buscar cliente por CPF inexistente ----------
    @Test
    void deveRetornar404QuandoClienteNaoExistir() throws Exception {
        Mockito.when(service.buscar("99999999999"))
                .thenThrow(new RuntimeException("Cliente não encontrado"));

        mockMvc.perform(get("/clientes/99999999999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Cliente não encontrado"));
    }

    // ---------- TC004 - Salvar cliente com dados válidos ----------
    @Test
    void deveSalvarClienteValido() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setCpf("11122233344");
        cliente.setNome("Ana");

        Mockito.when(service.salvar(any(Cliente.class))).thenReturn(cliente);

        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cpf").value("11122233344"))
                .andExpect(jsonPath("$.nome").value("Ana"));
    }

    // ---------- TC005 - Salvar cliente com dados inválidos ----------
    @Test
    void deveRetornar400AoSalvarClienteInvalido() throws Exception {
        Cliente clienteInvalido = new Cliente(); // campos obrigatórios ausentes

        Mockito.when(service.salvar(any()))
                .thenThrow(new RuntimeException("Dados inválidos"));

        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clienteInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Dados inválidos"));
    }

    // ---------- TC006 - Atualizar cliente existente ----------
    @Test
    void deveAtualizarClienteExistente() throws Exception {
        Cliente clienteAtualizado = new Cliente();
        clienteAtualizado.setCpf("12345678900");
        clienteAtualizado.setNome("José Atualizado");

        Mockito.when(service.atualizar(eq("12345678900"), any(Cliente.class)))
                .thenReturn(clienteAtualizado);

        mockMvc.perform(put("/clientes/12345678900")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clienteAtualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cpf").value("12345678900"))
                .andExpect(jsonPath("$.nome").value("José Atualizado"));
    }

    // ---------- TC007 - Atualizar cliente inexistente ----------
    @Test
    void deveRetornar404AoAtualizarClienteInexistente() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setNome("Cliente Não Existente");

        Mockito.when(service.atualizar(eq("99999999999"), any()))
                .thenThrow(new RuntimeException("Cliente não encontrado"));

        mockMvc.perform(put("/clientes/99999999999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Cliente não encontrado"));
    }

    // ---------- TC008 - Deletar cliente existente ----------
    @Test
    void deveDeletarClienteExistente() throws Exception {
        Mockito.doNothing().when(service).deletar("12345678900");

        mockMvc.perform(delete("/clientes/12345678900"))
                .andExpect(status().isNoContent());
    }

    // ---------- TC009 - Deletar cliente inexistente ----------
    @Test
    void deveRetornar404AoDeletarClienteInexistente() throws Exception {
        Mockito.doThrow(new RuntimeException("Cliente não encontrado"))
                .when(service).deletar("99999999999");

        mockMvc.perform(delete("/clientes/99999999999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Cliente não encontrado"));
    }
}

