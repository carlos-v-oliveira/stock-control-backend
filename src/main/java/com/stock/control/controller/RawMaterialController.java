package com.stock.control.controller;

import com.stock.control.domain.rawMaterial.RawMaterial;
import com.stock.control.domain.rawMaterial.RawMaterialCreateRequestDTO;
import com.stock.control.domain.rawMaterial.RawMaterialResponseDTO;
import com.stock.control.domain.rawMaterial.RawMaterialUpdateRequestDTO;
import com.stock.control.service.RawMaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/raw-materials")
@RequiredArgsConstructor
public class RawMaterialController {

    private final RawMaterialService rawMaterialService;

    @PostMapping
    public ResponseEntity<RawMaterialResponseDTO> create (@Valid @RequestBody RawMaterialCreateRequestDTO dto){

        RawMaterial saved = rawMaterialService.createRawMaterial(dto);

        RawMaterialResponseDTO response = new RawMaterialResponseDTO(
                saved.getCode(),
                saved.getName(),
                saved.getQuantity()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public Page<RawMaterialResponseDTO> getRawMaterials(@PageableDefault(size = 10, sort = "name") Pageable pageable){
        Page<RawMaterialResponseDTO> response = rawMaterialService.getAllMaterials(pageable);
        return ResponseEntity.status(HttpStatus.FOUND).body(response).getBody();
    }

    @GetMapping("/{code}")
    public ResponseEntity<RawMaterialResponseDTO> getRawMaterialByCode(@PathVariable String code){

        RawMaterialResponseDTO response = rawMaterialService.getMaterialByCode(code);
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<HttpStatus> deleteRawMaterial (@PathVariable String code){
        rawMaterialService.deleteRawMaterial(code);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{code}")
    public ResponseEntity<RawMaterialResponseDTO> deleteRawMaterial (@PathVariable String code, @RequestBody RawMaterialUpdateRequestDTO body){
        RawMaterialResponseDTO updated = rawMaterialService.updateRawMaterial(code, body);
        return ResponseEntity.ok(updated);
    }
}
