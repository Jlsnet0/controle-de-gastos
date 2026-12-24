package org.josneto.gastos.service;

import org.josneto.gastos.exception.RegraNegocioException;
import org.josneto.gastos.model.Categoria;
import org.josneto.gastos.repository.CategoriaRepository;
import org.josneto.gastos.repository.TransacaoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    CategoriaRepository repository;
    @Mock
    TransacaoRepository transacaoRepo;
    @InjectMocks
    CategoriaService service;

    @Test
    void naoDeveRemoverCategoriaEmUso(){
        when(repository.findById(1L)).thenReturn(Optional.of(new Categoria(1L, "Lazer")));
        when(transacaoRepo.existsByCategoriaId(1L)).thenReturn(true);

        assertThrows(RegraNegocioException.class, () -> service.remover(1L));
        verify(repository,  never()).deleteById(1L);
    }

    @Test
    void naoCriaNomeRepetido(){
        when(repository.existsByNome("Lazer")).thenReturn(true);

        assertThrows(RegraNegocioException.class, () -> service.criar("Lazer"));
        verify(repository, never()).save(any());
    }

    @Test
    void criaCategoriaComSucesso(){
        when(repository.existsByNome("Lazer")).thenReturn(false);
        when(repository.save(any(Categoria.class))).thenReturn(new Categoria(1L, "Lazer"));

        Categoria resultado = service.criar("Lazer");

        assertEquals(1L, resultado.getId());
        assertEquals("Lazer", resultado.getNome());
        verify(repository).save(any(Categoria.class));
    }

}