package com.example.Atv2505.services;


import com.example.Atv2505.models.ProdutoModel;
import com.example.Atv2505.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Serve para identifaicar que essa classe esta com a lógica de negócios da aplicação
public class ProdutoService {

    @Autowired // Serve para  fazer a injeção de dependência automática
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> findAll(){
        return produtoRepository.findAll();
    }

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public Optional<ProdutoModel> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }
}
