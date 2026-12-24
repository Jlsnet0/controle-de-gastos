package org.josneto.gastos.controller;

import jakarta.validation.Valid;
import org.josneto.gastos.dto.TransacaoRequest;
import org.josneto.gastos.dto.TransacaoResponse;
import org.josneto.gastos.model.enums.TipoTransacao;
import org.josneto.gastos.service.TransacaoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5500")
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
    public ResponseEntity<Page<TransacaoResponse>> listar(
            @RequestParam(required = false)LocalDate inicio,
            @RequestParam(required = false)LocalDate fim,
            @RequestParam(name = "tipo", required = false)TipoTransacao tipoTransacao,
            @PageableDefault(size = 10, sort = "data", direction = Sort.Direction.DESC)Pageable pageable){
        Page<TransacaoResponse> t = service.listar(inicio, fim, tipoTransacao, pageable);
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
