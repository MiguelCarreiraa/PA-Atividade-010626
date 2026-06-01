package com.example.Atv2505.models;

import jakarta.persistence.*;
import lombok.Data;

@Data // Lombok para não precisar criar o getters e setters
@Entity // Serve para Criar uma Entidade
@Table(name = "TBL_PRODUTOS") // Serve para dar nome para a tabela no banco.
public class ProdutoModel {


    @Id // Serve para o banco identificar que esta var é o id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Serve para criar id automatizados
    private Long id;
    @Column(name = "Produto Nome") // Serve para dar nome na coluna no banco
    private String nome;

    public ProdutoModel() {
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
}
