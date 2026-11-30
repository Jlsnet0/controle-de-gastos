package org.josneto.gastos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NovaCategoria(
        @NotBlank @Size(max = 60)
        String nome) {
}
