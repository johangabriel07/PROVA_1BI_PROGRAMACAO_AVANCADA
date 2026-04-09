package com.Produtos.produtos.controllers;

import com.Produtos.produtos.models.ProdutoModel;
import com.Produtos.produtos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;


    @PostMapping
    public ResponseEntity<ProdutoModel> criarProduto(@RequestBody ProdutoModel produtoModel) {
        ProdutoModel request = produtoService.criarProduto(produtoModel);

        URI uri = URI.create("/api/produtos/" + request.getId());
        return ResponseEntity.created(uri).body(request);
    }


    @GetMapping
    public ResponseEntity<List<ProdutoModel>> findAll(){
        List<ProdutoModel> request = produtoService.findAll();

        return ResponseEntity.ok().body(request);
    }



    @GetMapping("/{id}")
    public ResponseEntity<ProdutoModel> buscarProdutoPorId(@PathVariable Integer id) {
        ProdutoModel produto = produtoService.buscarProdutoPorId(id);

        return ResponseEntity.ok().body(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Integer id) {
        produtoService.deletarProduto(id);

        return ResponseEntity.noContent().build();
    }



    @PutMapping("/{id}")

    public ResponseEntity<ProdutoModel> atualizarProdutoPorId(@PathVariable Integer id, @RequestBody ProdutoModel produtoModel) {
        ProdutoModel produto = produtoService.atualizarProdutoPorId(id, produtoModel);

        return ResponseEntity.ok().body(produto);

    }
}
