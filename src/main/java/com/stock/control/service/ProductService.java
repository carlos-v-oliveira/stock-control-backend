package com.stock.control.service;

import com.stock.control.domain.product.AvailableProductResponseDTO;
import com.stock.control.domain.product.Product;
import com.stock.control.domain.product.ProductCreateRequestDTO;
import com.stock.control.domain.product.ProductResponseDTO;
import com.stock.control.domain.product.ProductUpdateRequestDTO;
import com.stock.control.domain.product.RawMaterialUsage;
import com.stock.control.domain.product.RawMaterialUsageDTO;
import com.stock.control.domain.rawMaterial.RawMaterial;
import com.stock.control.repositories.ProductRepository;
import com.stock.control.repositories.RawMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public Product createProduct(ProductCreateRequestDTO dto){
        if (productRepository.existsByCode(dto.code())) {
            throw new IllegalArgumentException("Código do produto já existe: " + dto.code());
        }

        Product newProduct = new Product();

        newProduct.setCode(dto.code());
        newProduct.setName(dto.name());
        newProduct.setPrice(dto.price());

        Set<RawMaterialUsage> usages = dto.raw_materials()
                .stream()
                .map(rm -> {
                    RawMaterialUsage usage = new RawMaterialUsage();
                    usage.setCode(rm.code());
                    usage.setQuantity(rm.quantity());
                    return usage;
                })
                .collect(Collectors.toSet());

        newProduct.setRawMaterials(usages);

        return productRepository.save(newProduct);
    }

    public Product updateProductByCode(String code, ProductUpdateRequestDTO dto) {

        if (!productRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Código do produto inexistente: " + code);
        }

        Product product = productRepository.findByCode(code);

        product.setName(dto.name());
        product.setPrice(dto.price());

        Set<RawMaterialUsage> usages = dto.raw_materials()
                .stream()
                .map(rm -> {
                    RawMaterialUsage usage = new RawMaterialUsage();
                    usage.setCode(rm.code());
                    usage.setQuantity(rm.quantity());
                    return usage;
                })
                .collect(Collectors.toSet());

        product.setRawMaterials(usages);

        return productRepository.save(product);
    }

    public Page<ProductResponseDTO> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);

        return products.map(p -> new ProductResponseDTO(
                p.getCode(),
                p.getName(),
                p.getPrice(),
                p.getRawMaterials()
                        .stream()
                        .map(rm -> new RawMaterialUsageDTO(
                                rm.getCode(),
                                rm.getQuantity()
                        ))
                        .collect(Collectors.toSet())
        ));
    }

    public ProductResponseDTO getProductByCode(String code) {

        if (!productRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Código do produto inexistente: " + code);
        }

        Product product = productRepository.findByCode(code);

        return new ProductResponseDTO(
                product.getCode(),
                product.getName(),
                product.getPrice(),
                product.getRawMaterials()
                        .stream()
                        .map(rm -> new RawMaterialUsageDTO(
                                rm.getCode(),
                                rm.getQuantity()
                        ))
                        .collect(Collectors.toSet())
        );
    }

    public void deleteProductByCode(String code) {

        if (!productRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Código do produto inexistente: " + code);
        }

        Product product = productRepository.findByCode(code);
        productRepository.delete(product);
    }

    public List<AvailableProductResponseDTO> getAvailableProducts(){

        List<Product> products = productRepository.findAll();
        List<AvailableProductResponseDTO> availableProducts = new ArrayList<>();

        for(Product product : products){

            int available = Integer.MAX_VALUE;

            for(RawMaterialUsage usage : product.getRawMaterials()){
                if(rawMaterialRepository.existsByCode(usage.getCode())){
                    RawMaterial material = rawMaterialRepository.findByCode(usage.getCode());
                    if(material.getQuantity() < usage.getQuantity()){
                        available = 0;
                        break;
                    } else if ((material.getQuantity()/ usage.getQuantity()) < available) {
                        available = material.getQuantity()/ usage.getQuantity();
                    }
                } else {
                    available = 0;
                    break;
                }
            }
            if(available > 0 && available != Integer.MAX_VALUE){
                availableProducts.add(
                    new AvailableProductResponseDTO(
                            product.getCode(),
                            product.getName(),
                            product.getPrice(),
                            available
                    )
                );
            }
        }

        return availableProducts.stream()
                .sorted(Comparator.comparing(AvailableProductResponseDTO::price).reversed())
                .toList();
    }
}
