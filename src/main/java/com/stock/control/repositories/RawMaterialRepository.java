package com.stock.control.repositories;

import com.stock.control.domain.rawMaterial.RawMaterial;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, UUID> {
    boolean existsByCode(String code);
    RawMaterial findByCode(String code);
    Page<RawMaterial> findAll(Pageable pageable);
}
