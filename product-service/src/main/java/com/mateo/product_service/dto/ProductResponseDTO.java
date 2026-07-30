package com.mateo.product_service.dto;

import com.mateo.product_service.product.TipoProducto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponseDTO(
        Long id,
        Long clienteId,
        TipoProducto tipo,
        BigDecimal montoAsociado,
        boolean activo,
        LocalDateTime fechaAlta
) {
}
