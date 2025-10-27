package com.generation.farmacialegal.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.farmacialegal.model.Produto;
import com.generation.farmacialegal.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController // indica que a classe é um controlador REST
@RequestMapping("/produtos")// mapeia a URL base para os endpoints do controlador
@CrossOrigin(origins = "*", allowedHeaders = "*") // permite requisições de qualquer origem
public class ProdutoController {

	@Autowired // injeta a dependência do repositório de produtos
	private ProdutoRepository produtoRepository;
	
	@GetMapping // listar todos os produtos
	public ResponseEntity<List<Produto>> getAll() {
		return ResponseEntity.ok(produtoRepository.findAll());
	}
	
	@GetMapping("/{id}") // listar produto por id
	public ResponseEntity<Produto> getById(@PathVariable Long id){ // mapeia o id da URL para o parâmetro do método
        return produtoRepository.findById(id) // busca o produto pelo id
                .map(resposta -> ResponseEntity.ok(resposta)) // se encontrado, retorna o produto com status 200
                .orElse(ResponseEntity.notFound().build()); // se não encontrado, retorna status 404
	}
	
	@GetMapping("/nome/{nome}") // listar por nome
    public ResponseEntity<Object> getAllByNome(@PathVariable String nome){ // mapeia o nome da URL para o parâmetro do método
        return ResponseEntity.ok(produtoRepository.findAllByNomeContainingIgnoreCase(nome)); // busca produtos cujo nome contenha o parâmetro, ignorando maiúsculas/minúsculas
}
	@PostMapping // criar produto
	public ResponseEntity<Produto> post(@Valid @RequestBody Produto produto){
		produto.setId(null);
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
	}
	
	@PutMapping // atualizar produto
    public ResponseEntity<Produto> put(@Valid @RequestBody Produto produto){
        return produtoRepository.findById(produto.getId())
            .map(resposta -> ResponseEntity.status(HttpStatus.OK).body(produtoRepository.save(produto)))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
}
	@ResponseStatus(HttpStatus.NO_CONTENT) // deletar produto
	@DeleteMapping ("/{id}") 
	public void delete(@PathVariable Long id) {
		Optional<Produto> produto = produtoRepository.findById(id);
		if(produto.isEmpty()) 
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		produtoRepository.deleteById(id); 
	}

	// Produtos com preço menor que 90
		@GetMapping("/preco/menor/{valor}")
		public ResponseEntity<Object> getProdutosMenorQue(@PathVariable BigDecimal valor) {
		    return ResponseEntity.ok(produtoRepository.findAllByPrecoLessThanOrderByPrecoDesc(valor));
		}

		// Produtos com preço maior que 100
		@GetMapping("/preco/maior/{valor}")
		public ResponseEntity<Object> getProdutosMaiorQue(@PathVariable BigDecimal valor) {
		    return ResponseEntity.ok(produtoRepository.findAllByPrecoGreaterThanOrderByPrecoAsc(valor));
		}
	}



