package com.stock.control.controller;

import com.stock.control.domain.product.AvailableProductResponseDTO;
import com.stock.control.domain.product.Product;
import com.stock.control.domain.product.ProductCreateRequestDTO;
import com.stock.control.domain.product.ProductResponseDTO;
import com.stock.control.domain.product.ProductUpdateRequestDTO;
import com.stock.control.domain.product.RawMaterialUsageDTO;
import com.stock.control.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponseDTO createNewProduct(@Valid @RequestBody ProductCreateRequestDTO body){
        Product saved = productService.createProduct(body);

        return new ProductResponseDTO(saved.getCode(), saved.getName(), saved.getPrice(), saved.getRawMaterials()
                .stream()
                .map(rmu -> new RawMaterialUsageDTO(rmu.getCode(),rmu.getQuantity()))
                .collect(Collectors.toSet()));
    }

    @PutMapping("/{code}")
    public ProductResponseDTO updateProduct(@PathVariable String code, @Valid @RequestBody ProductUpdateRequestDTO dto){
        Product updated = productService.updateProductByCode(code, dto);

        return new ProductResponseDTO(updated.getCode(), updated.getName(), updated.getPrice(), updated.getRawMaterials()
                .stream()
                .map(rmu -> new RawMaterialUsageDTO(rmu.getCode(),rmu.getQuantity()))
                .collect(Collectors.toSet()));
    }

    @GetMapping
    public Page<ProductResponseDTO> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return productService.getAllProducts(page, size);
    }

    @GetMapping("/{code}")
    public ProductResponseDTO getProduct(@PathVariable String code) {
        return productService.getProductByCode(code);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<HttpStatus> deleteProduct (@PathVariable String code){
        productService.deleteProductByCode(code);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    public List<AvailableProductResponseDTO> getAvailableProducts() {
        return productService.getAvailableProducts();
    }
}
