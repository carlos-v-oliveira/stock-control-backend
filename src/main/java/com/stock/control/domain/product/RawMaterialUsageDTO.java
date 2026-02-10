package com.stock.control.domain.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record RawMaterialUsageDTO(
        @NotBlank(message = "Necessário código da matéria prima.")
        String code,

        @Positive(message = "Quantidade de matéria prima deve ser maior do que 0.")
        int quantity) {
}
