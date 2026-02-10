package com.stock.control.domain.product;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.Set;

public record ProductCreateRequestDTO(
        @NotBlank(message = "Produto precisa de um código válido.")
        String code,

        @NotBlank(message = "Produto precisa de um nome válido.")
        String name,

        @Positive(message = "Preço deve ser positivo")
        BigDecimal price,

        @NotEmpty(message = "Produto precisa ter uma ou mais matérias primas.")
        @Valid
        Set<RawMaterialUsageDTO> raw_materials) {
}
