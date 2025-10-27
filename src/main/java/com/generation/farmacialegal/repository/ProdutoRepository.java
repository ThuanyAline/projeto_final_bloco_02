package com.generation.farmacialegal.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.generation.farmacialegal.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findAllByNomeContainingIgnoreCase(String nome);

    List<Produto> findAllByPrecoLessThanOrderByPrecoDesc(BigDecimal valor);

    List<Produto> findAllByPrecoGreaterThanOrderByPrecoAsc(BigDecimal valor);
}
