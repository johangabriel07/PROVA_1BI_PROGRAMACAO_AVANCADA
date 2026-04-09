package com.Produtos.produtos.services;


import com.Produtos.produtos.models.ProdutoModel;
import com.Produtos.produtos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }


    public List<ProdutoModel> findAll(){
        return produtoRepository.findAll();
    }


    public ProdutoModel buscarProdutoPorId(Integer id){
        return produtoRepository.findById(id).get();
    }


    public void deletarProduto(Integer id){
        produtoRepository.deleteById(id);
    }


    public ProdutoModel atualizarProdutoPorId(Integer id, ProdutoModel produtoModel){
        ProdutoModel produto = produtoRepository.findById(id).get();
        produto.setNome(produtoModel.getNome());
        produto.setDescricao(produtoModel.getDescricao());
        produto.setPreco(produtoModel.getPreco());
        produto.setStatus(produtoModel.getStatus());
        return produtoRepository.save(produto);
    }





}
