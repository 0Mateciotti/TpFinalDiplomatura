package com.mateo.customer_service.dto;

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
