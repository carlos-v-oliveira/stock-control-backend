package com.stock.control.repositories;

import com.stock.control.domain.rawMaterial.RawMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, UUID> {
}
