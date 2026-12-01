package com.dt2.gtaVI.controller;

import com.dt2.gtaVI.entities.Armas;
import com.dt2.gtaVI.repository.ArmaRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/armas")
@Tag(name = "Armas", description = "Gerenciamento do arsenal e armamentos")
public class ArmasController {

    private final ArmaRepository armasRepository;

    public ArmasController(ArmaRepository armasRepository) {
        this.armasRepository = armasRepository;
    }

    @PostMapping
    public String criarArmas(@Valid @RequestBody Armas armas){
        try {
            armasRepository.save(armas);
            return "Arma criada com sucesso";
        }catch (Exception e){
            return "Erro ao criar Armas";
        }
    }

    @GetMapping
    public List<Armas> mostrar(){
        return armasRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deletarArmas(@PathVariable int id){
        armasRepository.deleteById(id);
    }

    @GetMapping("/{id}")
    public void buscarId (@PathVariable int id){
        armasRepository.findById(id);
    }

    @PutMapping("/{id}")
    public void atualizarArmas(@Valid @PathVariable int id, @RequestBody Armas a){

        Armas arma = armasRepository.getReferenceById(id);
        arma.setNome(a.getNome());
        arma.setFabricante(a.getFabricante());
        arma.setImg(a.getImg());
        arma.setDescricao(a.getDescricao());
    }
}
