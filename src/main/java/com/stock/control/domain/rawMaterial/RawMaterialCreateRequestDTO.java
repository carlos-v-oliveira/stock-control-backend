package com.stock.control.domain.rawMaterial;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record RawMaterialCreateRequestDTO(
        @NotBlank(message = "A matéria prima precisa de um código válido.")
        String code,

        @NotBlank(message = "A matéria prima precisa de um nome válido.")
        String name,


        @PositiveOrZero(message = "Quantidade precisa ser um valor positivo ou zero.")
        int quantity) {}
