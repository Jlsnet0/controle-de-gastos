package org.josneto.gastos.controller;

import jakarta.validation.Valid;
import org.josneto.gastos.dto.TransacaoRequest;
import org.josneto.gastos.dto.TransacaoResponse;
import org.josneto.gastos.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/transacoes")
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<TransacaoResponse> buscarPorId(@PathVariable Long id){
        TransacaoResponse t = service.buscarPorId(id);
        return ResponseEntity.ok().body(t);
    }

    @GetMapping
    public ResponseEntity<List<TransacaoResponse>> listar(){
        List<TransacaoResponse> t = service.listar();
        return ResponseEntity.ok().body(t);
    }

    @PostMapping
    public ResponseEntity<TransacaoResponse> criar(@Valid @RequestBody TransacaoRequest dto){
        TransacaoResponse t = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<TransacaoResponse> atualizar(@PathVariable Long id,@Valid @RequestBody TransacaoRequest req){
        TransacaoResponse t = service.atualizar(id, req);
        return ResponseEntity.ok().body(t);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
