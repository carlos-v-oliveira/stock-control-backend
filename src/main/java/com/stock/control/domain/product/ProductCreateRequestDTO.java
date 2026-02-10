package com.stock.control.domain.product;

import java.math.BigDecimal;
import java.util.Set;

public record ProductCreateRequestDTO(String code, String name, BigDecimal value, Set<RawMaterialUsageDTO> rawMaterials) {
}
