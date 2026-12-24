package org.josneto.gastos.service;

import org.josneto.gastos.dto.SaldoResponse;
import org.josneto.gastos.dto.TransacaoRequest;
import org.josneto.gastos.exception.RecursoNaoEncontradoException;
import org.josneto.gastos.model.Transacao;
import org.josneto.gastos.model.enums.TipoTransacao;
import org.josneto.gastos.repository.TransacaoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransacaoServiceTest {

    @Mock
    TransacaoRepository repository;
    @Mock
    CategoriaService categoriaService;
    @InjectMocks
    TransacaoService service;

    @Test
    void saldoDoMesCalculaCerto(){
        when(repository.somar(eq(TipoTransacao.RECEITA), any(), any()))
                .thenReturn(new BigDecimal("3000.00"));
        when(repository.somar(eq(TipoTransacao.DESPESA), any(), any()))
                .thenReturn(new BigDecimal("470.50"));

        SaldoResponse res = service.saldo(YearMonth.of(2026, 11));

        assertEquals(new BigDecimal("2529.50"), res.saldo());
    }

    @Test
    void naoCriaComCategoriaInexistente() {
        when(categoriaService.buscarPorId(99L))
                .thenThrow(new RecursoNaoEncontradoException("Categoria não encontrada"));

        TransacaoRequest req = new TransacaoRequest(
                "Almoço", new BigDecimal("35.00"), LocalDate.now(), TipoTransacao.DESPESA, 99L
        );

        assertThrows(RecursoNaoEncontradoException.class, () -> service.criar(req));
        verify(repository, never()).save(any());
    }


    @Test
    void apagaTransacaoExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Transacao()));

        service.remover(1L);

        verify(repository).deleteById(1L);
    }
}