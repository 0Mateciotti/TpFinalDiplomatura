package com.mateo.customer_service.client;

import com.mateo.customer_service.dto.ProductResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/cliente/{clienteId}")
    List<ProductResponseDTO> getProductsByClienteId(@PathVariable("clienteId") Long clienteId);
}
