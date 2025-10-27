package com.generation.farmacialegal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.farmacialegal.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	
}
