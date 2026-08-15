package com.example.MercadoExpress.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.MercadoExpress.model.Produto;
import com.example.MercadoExpress.repository.ProdutoRepository;

@RestController
@RequestMapping("/mercado")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        List<Produto> produtos = produtoRepository.findAll();
        if (produtos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        for (Produto produto : produtos) {
            Long id = produto.getId();
            produto.add(linkTo(methodOn(ProdutoController.class).buscarPorId(id)).withSelfRel());
            produto.add(linkTo(methodOn(ProdutoController.class).listarTodos()).withRel("produtos"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Produto produto = produtoOpt.get();
        produto.add(linkTo(methodOn(ProdutoController.class).buscarPorId(id)).withSelfRel());
        produto.add(linkTo(methodOn(ProdutoController.class).listarTodos()).withRel("produtos"));
        return ResponseEntity.status(HttpStatus.OK).body(produto);
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
        Produto salvo = produtoRepository.save(produto);
        salvo.add(linkTo(methodOn(ProdutoController.class).buscarPorId(salvo.getId())).withSelfRel());
        salvo.add(linkTo(methodOn(ProdutoController.class).listarTodos()).withRel("produtos"));
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Produto produto = produtoOpt.get();
        produto.setNome(produtoAtualizado.getNome());
        produto.setTipo(produtoAtualizado.getTipo());
        produto.setSetor(produtoAtualizado.getSetor());
        produto.setTamanho(produtoAtualizado.getTamanho());
        produto.setPreco(produtoAtualizado.getPreco());

        Produto atualizado = produtoRepository.save(produto);
        atualizado.add(linkTo(methodOn(ProdutoController.class).buscarPorId(atualizado.getId())).withSelfRel());
        atualizado.add(linkTo(methodOn(ProdutoController.class).listarTodos()).withRel("produtos"));

        return ResponseEntity.status(HttpStatus.OK).body(atualizado);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Produto> atualizarParcial(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Produto produto = produtoOpt.get();
        
        if (produtoAtualizado.getNome() != null) produto.setNome(produtoAtualizado.getNome());
        if (produtoAtualizado.getTipo() != null) produto.setTipo(produtoAtualizado.getTipo());
        if (produtoAtualizado.getSetor() != null) produto.setSetor(produtoAtualizado.getSetor());
        if (produtoAtualizado.getTamanho() != null) produto.setTamanho(produtoAtualizado.getTamanho());
        if (produtoAtualizado.getPreco() != null) produto.setPreco(produtoAtualizado.getPreco());

        Produto atualizado = produtoRepository.save(produto);
        atualizado.add(linkTo(methodOn(ProdutoController.class).buscarPorId(atualizado.getId())).withSelfRel());
        atualizado.add(linkTo(methodOn(ProdutoController.class).listarTodos()).withRel("produtos"));

        return ResponseEntity.status(HttpStatus.OK).body(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        produtoRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}