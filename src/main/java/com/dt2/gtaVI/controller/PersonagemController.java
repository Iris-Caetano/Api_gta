package com.dt2.gtaVI.controller;

import com.dt2.gtaVI.entities.Personagem;
import com.dt2.gtaVI.repository.PersonagemRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/personagens")
@Tag(name = "Personagens", description = "Gerenciamento dos personagens da trama")
public class PersonagemController {

    private final PersonagemRepository repository;
    public PersonagemController(PersonagemRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public String criarPersonagem(@Valid @RequestBody Personagem lucas){
        try {
            repository.save(lucas);
            return "Salvo com sucesso";
        }catch (Exception e){
            return "Dados incorretos";
        }
    }
    //mostar todos
    @GetMapping
    public List<Personagem> mostrar(){
        return repository.findAll();
    }

    //deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id){
        repository.deleteById(id);
    }

    //buscar por id
    @GetMapping("/{id}")
    public void buscarId(@PathVariable int id){
        repository.findById(id);
    }

    //alterar
    @PutMapping("/{id}")
    public void atualizar(@Valid @PathVariable int id, @RequestBody Personagem p){

        Personagem personagem = repository.getReferenceById(id);
        personagem.setNome(p.getNome());
        personagem.setApelido(p.getApelido());
        personagem.setCategoria(p.getCategoria());
        personagem.setDescricao(p.getDescricao());
        personagem.setImagem(p.getImagem());

    }
}
