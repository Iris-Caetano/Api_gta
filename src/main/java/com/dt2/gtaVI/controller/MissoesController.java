package com.dt2.gtaVI.controller;


import com.dt2.gtaVI.entities.Missoes;
import com.dt2.gtaVI.repository.MisaoRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/missoes")
@Tag(name = "Missões", description = "Gerenciamento de missões e objetivos")
public class MissoesController {

    private final MisaoRepository repository;

    public MissoesController(MisaoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String criarMissoe(@Valid @RequestBody Missoes missoes){
        try {
            repository.save(missoes);
            return "Criado com sucesso";
        }catch (Exception ex){
            return "Erro ao criar missões";
        }
    }

    @GetMapping
    public List<Missoes> mostrarMissoes(){
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deletarMissoe(@PathVariable int id){
        repository.deleteById(id);
    }

    @GetMapping("/{id}")
    public void buscarIDMissoe(@PathVariable int id){
        repository.findById(id);
    }

    @PutMapping("/{id}")
    public void atualizarMissoe(@Valid @PathVariable int id, @RequestBody Missoes m){

        Missoes missoes = repository.getReferenceById(id);
        missoes.setNome(m.getNome());
        missoes.setLocal(m.getLocal());
        missoes.setImagem(m.getImagem());
        missoes.setDescricao(m.getDescricao());
    }
}
