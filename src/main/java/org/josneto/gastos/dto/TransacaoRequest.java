package org.josneto.gastos.dto;

import org.josneto.gastos.model.enums.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoRequest(
        String descricao,
        BigDecimal valor,
        LocalDate data,
        TipoTransacao tipoTransacao,
        Long categoriaId
) {}
