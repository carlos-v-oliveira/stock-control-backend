package com.stock.control.domain.product;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stock.control.domain.product.RawMaterialUsage;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Set;

@Converter(autoApply = false)
public class RawMaterialUsageConverter implements AttributeConverter<Set<RawMaterialUsage>, String> {

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(Set<RawMaterialUsage> attribute) {
        try {
            return mapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error converting raw materials to JSON", e);
        }
    }

    @Override
    public Set<RawMaterialUsage> convertToEntityAttribute(String dbData) {
        try {
            return mapper.readValue(
                    dbData,
                    new TypeReference<Set<RawMaterialUsage>>() {}
            );
        } catch (Exception e) {
            throw new IllegalArgumentException("Error reading raw materials JSON", e);
        }
    }
}

