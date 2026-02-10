package com.stock.control.service;

import com.stock.control.domain.rawMaterial.RawMaterial;
import com.stock.control.domain.rawMaterial.RawMaterialCreateRequestDTO;
import com.stock.control.domain.rawMaterial.RawMaterialResponseDTO;
import com.stock.control.domain.rawMaterial.RawMaterialUpdateRequestDTO;
import com.stock.control.repositories.RawMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class RawMaterialService {

    private final RawMaterialRepository rawMaterialRepository;

    public RawMaterial createRawMaterial (RawMaterialCreateRequestDTO dto){

        if (rawMaterialRepository.existsByCode(dto.code())) {
            throw new IllegalArgumentException("Código da materia prima já existe: " + dto.code());
        }

        RawMaterial newRawMaterial = new RawMaterial();

        newRawMaterial.setCode(dto.code());
        newRawMaterial.setName(dto.name());
        newRawMaterial.setQuantity(dto.quantity());

        return rawMaterialRepository.save(newRawMaterial);
    }

    public Page<RawMaterialResponseDTO> getAllMaterials(Pageable pageable){
        return rawMaterialRepository.findAll(pageable)
                .map(r-> new RawMaterialResponseDTO(r.getCode(), r.getName(),r.getQuantity()));
    }

    public RawMaterialResponseDTO getMaterialByCode(String code){
        if(!rawMaterialRepository.existsByCode(code)){
            throw new IllegalArgumentException("Código inexistente.");
        }
        RawMaterial response = rawMaterialRepository.findByCode(code);
        return new RawMaterialResponseDTO(response.getCode(), response.getName(), response.getQuantity());
    }

    public void deleteRawMaterial(String code){

        if(!rawMaterialRepository.existsByCode(code)){
            throw new IllegalArgumentException("Código inexistente: " + code);
        }

        rawMaterialRepository.delete(rawMaterialRepository.findByCode(code));
    }

    public RawMaterialResponseDTO updateRawMaterial(String code, RawMaterialUpdateRequestDTO requestDTO){

        if(!rawMaterialRepository.existsByCode(code)){
            throw new IllegalArgumentException("Código inexistente: " + code);
        }

        RawMaterial rawMaterial = rawMaterialRepository.findByCode(code);
        rawMaterial.setName(requestDTO.name());
        rawMaterial.setQuantity(requestDTO.quantity());

        RawMaterial updated = rawMaterialRepository.save(rawMaterial);

        return new RawMaterialResponseDTO(updated.getCode(), updated.getName(), updated.getQuantity());
    }
}
