package org.josneto.gastos.dto;

import java.math.BigDecimal;

public record TotalPorCategoria(
        String categoria,
        BigDecimal total
) {
}
