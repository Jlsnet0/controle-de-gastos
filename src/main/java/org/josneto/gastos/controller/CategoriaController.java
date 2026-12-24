package org.josneto.gastos.controller;

import jakarta.validation.Valid;
import org.josneto.gastos.dto.NovaCategoria;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping(value = "/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Categoria> listar(){
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Categoria> criar(@Valid @RequestBody NovaCategoria dto){
        Categoria novaCategoria = service.criar(dto.nome());
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCategoria);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Long id){
        Categoria categoria = service.buscarPorId(id);
        return ResponseEntity.ok().body(categoria);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Categoria> atualizar(@PathVariable Long id, @Valid @RequestBody NovaCategoria categoria){
        Categoria c = service.atualizar(id, categoria);
        return ResponseEntity.ok().body(c);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
