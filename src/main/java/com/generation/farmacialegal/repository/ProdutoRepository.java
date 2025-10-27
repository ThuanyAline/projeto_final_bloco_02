package com.generation.farmacialegal.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.farmacialegal.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	Object findAllByNomeContainingIgnoreCase(String nome);

	Object findAllByPrecoLessThanOrderByPrecoDesc(BigDecimal valor);

	Object findAllByPrecoGreaterThanOrderByPrecoAsc(BigDecimal valor);
}