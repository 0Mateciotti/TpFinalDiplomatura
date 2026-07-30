package com.mateo.product_service.product;

import com.mateo.product_service.dto.ProductRequestDTO;
import com.mateo.product_service.dto.ProductResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setClienteId(dto.clienteId());
        product.setTipo(dto.tipo());
        product.setMontoAsociado(dto.montoAsociado());
        product.setActivo(dto.activo());
        return product;
    }

    public ProductResponseDTO toResponseDTO(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getClienteId(),
                product.getTipo(),
                product.getMontoAsociado(),
                product.isActivo(),
                product.getFechaAlta()
        );
    }
}
