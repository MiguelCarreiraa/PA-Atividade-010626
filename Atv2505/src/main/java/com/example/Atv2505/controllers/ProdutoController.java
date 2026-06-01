package com.example.Atv2505.controllers;

import com.example.Atv2505.models.ProdutoModel;
import com.example.Atv2505.services.ProdutoService;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping(path = "/produtos") // Serve para atribuirmos qual o nome do endpoint da nossa api
@RestController // Serve para indicar que essa classe fara a função de controller na nossa api lidando com requisições HTTP e retornando dados
public class ProdutoController {

    @Autowired// Serve para  fazer a injeção de dependência automática
    private ProdutoService produtoService;

    @GetMapping // Serve para identificar que a função Get no PostMan/Swagger faz a função de findAll()
    public ResponseEntity<List<ProdutoModel>> findAllProduto(){
        return ResponseEntity.ok(produtoService.findAll());
    }

    @GetMapping("/{id}")// Serve para identificar que a função Get mais um /id no PostMan/Swagger faz a função de procurar um determinado prduto
    public ResponseEntity<ProdutoModel> buscarProduto(@PathVariable Long id){
        Optional<ProdutoModel> produto = produtoService.buscarPorId(id);

        if(produto.isPresent()){
            return  ResponseEntity.ok(produto.get());
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping // Serve para identificar que a função Post no PostMan/Swagger faz a função de criarProduto()
    public ResponseEntity<ProdutoModel> criarProduto(@RequestBody ProdutoModel produtoModel){
        ProdutoModel novo = produtoService.criarProduto(produtoModel);
        return  ResponseEntity.status(201).body(novo);
    }


}
