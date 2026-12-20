package org.josneto.gastos.dto;

import jakarta.validation.constraints.*;
import org.josneto.gastos.model.enums.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoRequest(
        @NotBlank @Size(max = 120)
        String descricao,

        @Digits(integer = 10, fraction = 2)
        @NotNull @Positive
        BigDecimal valor,

        @NotNull @PastOrPresent
        LocalDate data,

        @NotNull
        TipoTransacao tipoTransacao,

        @NotNull
        Long categoriaId
) {}
