package com.generation.farmacialegal.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "produtos")
public class Produto {

	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Nome é obrigatório")
	 private String nome;
	
	 @Column(columnDefinition = "TEXT")
	 private String descricao;
	 @NotNull(message = "Preço é obrigatório")
	 
	 @Positive(message = "Preço deve ser positivo")
	 private BigDecimal preco;

	 @NotNull
	 private Integer estoque = 0;	
	
	 public Produto() {}
	 public Produto(String nome, String descricao, BigDecimal preco, Integer estoque) {
	 this.nome = nome;
	 this.descricao = descricao;
	 this.preco = preco;
	 this.estoque = estoque;
	 }
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getNome() {
		 return nome;
	 }
	 public void setNome(String nome) {
		 this.nome = nome;
	 }
	 public String getDescricao() {
		 return descricao;
	 }
	 public void setDescricao(String descricao) {
		 this.descricao = descricao;
	 }
	 public BigDecimal getPreco() {
		 return preco;
	 }
	 public void setPreco(BigDecimal preco) {
		 this.preco = preco;
	 }
	 public Integer getEstoque() {
		 return estoque;
	 }
	 public void setEstoque(Integer estoque) {
		 this.estoque = estoque;
	 }

}

