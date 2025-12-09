package com.supermercado.repository;

import com.supermercado.model.CompraItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompraItemRepository extends JpaRepository<CompraItem, Long> {
}
