package com.stock.control.domain.product;

import java.math.BigDecimal;

public record AvailableProductResponseDTO(
        String code,
        String name,
        BigDecimal price,
        int availableQuantity
) {}
