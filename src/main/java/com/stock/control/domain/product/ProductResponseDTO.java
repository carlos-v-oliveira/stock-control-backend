package com.stock.control.domain.product;

import java.math.BigDecimal;
import java.util.Set;

public record ProductResponseDTO(String code, String name, BigDecimal price, Set<RawMaterialUsageDTO> rawMaterials) {
}
