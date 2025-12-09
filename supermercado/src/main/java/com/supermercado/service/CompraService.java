package com.supermercado.service;

import com.supermercado.model.Compra;
import com.supermercado.model.CompraItem;
import com.supermercado.model.Produto;
import com.supermercado.repository.CompraItemRepository;
import com.supermercado.repository.CompraRepository;
import com.supermercado.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CompraService {

    private final CompraRepository compraRepository;
    private final CompraItemRepository itemRepository;
    private final ProdutoRepository produtoRepository;

    public CompraService(
            CompraRepository compraRepository,
            CompraItemRepository itemRepository,
            ProdutoRepository produtoRepository
    ) {
        this.compraRepository = compraRepository;
        this.itemRepository = itemRepository;
        this.produtoRepository = produtoRepository;
    }

    // ------------------------- NOVOS MÉTODOS -------------------------

    public List<Compra> listar() {
        return compraRepository.findAll();
    }

    public Compra buscar(String id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compra não encontrada"));
    }

    // ------------------------- MÉTODOS DO CONTROLLER -------------------------

    public Compra criarCompra(Compra compra) {
        compra.setFinalizada(false);
        compra.setValorTotal(0.0);
        return compraRepository.save(compra);
    }

    @Transactional
    public Compra adicionarItem(String idCompra, CompraItem itemDTO) {

        Compra compra = buscar(idCompra);

        Produto produto = produtoRepository.findById(itemDTO.getProduto().getCodigo())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if (!produto.removerEstoque(itemDTO.getQuantidade())) {
            throw new RuntimeException("Estoque insuficiente");
        }

        produtoRepository.save(produto);

        CompraItem item = new CompraItem();
        item.setCompra(compra);
        item.setProduto(produto);
        item.setQuantidade(itemDTO.getQuantidade());
        item.calcularSubtotal();

        itemRepository.save(item);

        compra.getItens().add(item);

        compra.setValorTotal(
                compra.getItens().stream().mapToDouble(CompraItem::getSubtotal).sum()
        );

        return compraRepository.save(compra);
    }

    @Transactional
    public Compra finalizarCompra(String idCompra) {
        Compra compra = buscar(idCompra);
        compra.setFinalizada(true);
        return compraRepository.save(compra);
    }
}


