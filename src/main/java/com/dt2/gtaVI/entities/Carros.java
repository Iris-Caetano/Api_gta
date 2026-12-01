package com.dt2.gtaVI.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

@Entity
public class Carros {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank
    private String nome;
    @NotBlank
    private String marca;
    @URL(message = "A imagem deve ser uma URL válida")
    @Column(columnDefinition = "TEXT")
    private String imagem;
    @NotBlank
    private String descricao;

    public Carros(int id, String nome, String marca, String imagem, String descricao) {
        this.id = id;
        this.nome = nome;
        this.marca = marca;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Carros(String nome, String marca, String imagem, String descricao) {
        this.nome = nome;
        this.marca = marca;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Carros() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
