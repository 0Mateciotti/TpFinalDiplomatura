package com.mateo.product_service.dto;

import com.mateo.product_service.product.TipoProducto;

import java.math.BigDecimal;

public record ProductRequestDTO(
        Long clienteId,
        TipoProducto tipo,
        BigDecimal montoAsociado,
        boolean activo
) {
}
