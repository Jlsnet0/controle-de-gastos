package org.josneto.gastos.dto;

import java.math.BigDecimal;

public record SaldoResponse(
        BigDecimal receitas,
        BigDecimal despesas,
        BigDecimal saldo
) {
}
