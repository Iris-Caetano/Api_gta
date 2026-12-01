package com.dt2.gtaVI.controller;

import com.dt2.gtaVI.entities.Carros;
import com.dt2.gtaVI.repository.CarroRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/veiculos")
@Tag(name = "Veículos", description = "Gerenciamento de carros e veículos")
public class CarroController {

    private final CarroRepository repository;
    public CarroController(CarroRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String criarCarro(@Valid @RequestBody Carros carros) {
        try {
            repository.save(carros);
            return "Carro criado com sucesso";
        } catch (Exception e) {
            return "Erro ao criar o carro";
        }
    }

    @GetMapping
    public List<Carros> listarCarros() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deletarCarro(@PathVariable int id) {
        repository.deleteById(id);
    }

    @GetMapping("/{id}")
    public void buscarId(@PathVariable int id) {
        repository.findById(id);
    }

    @PutMapping("/{id}")
    public void atualizarCarro(@Valid @PathVariable int id, @RequestBody Carros c) {

        Carros carros = repository.getReferenceById(id);
        carros.setNome(c.getNome());
        carros.setMarca(c.getMarca());
        carros.setImagem(c.getImagem());
        carros.setDescricao(c.getDescricao());

    }
}
