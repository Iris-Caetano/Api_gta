package com.dt2.gtaVI.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

@Entity
public class Missoes {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank
    private String nome;
    @NotBlank
    private String local;
    @URL(message = "A imagem deve ser uma URL válida")
    @NotBlank
    private String imagem;
    @Column(columnDefinition = "TEXT")
    @NotBlank
    private String descricao;

    public Missoes(int id, String nome, String local, String imagem, String descricao) {
        this.id = id;
        this.nome = nome;
        this.local = local;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Missoes(String nome, String local, String imagem, String descricao) {
        this.nome = nome;
        this.local = local;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Missoes(){}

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

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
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
