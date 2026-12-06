package org.josneto.gastos.controller;

import org.josneto.gastos.dto.SaldoResponse;
import org.josneto.gastos.dto.TotalPorCategoria;
import org.josneto.gastos.service.TransacaoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping(value = "/relatorios")
public class RelatoriosController {

    private final TransacaoService service;

    public RelatoriosController(TransacaoService service) {
        this.service = service;
    }

    @GetMapping(value = "/saldo")
    public ResponseEntity<SaldoResponse> saldo(@RequestParam @DateTimeFormat(pattern = "yyyy-MM")YearMonth mes){
        SaldoResponse saldoResponse = service.saldo(mes);
        return ResponseEntity.ok().body(saldoResponse);
    }

    @GetMapping(value = "por-categoria")
    public ResponseEntity<List<TotalPorCategoria>> totalPorCategoria(@RequestParam @DateTimeFormat(pattern = "yyyy-MM")YearMonth mes){
        List<TotalPorCategoria> lista = service.totalPorCategoria(mes);
        return ResponseEntity.ok().body(lista);
    }
}
