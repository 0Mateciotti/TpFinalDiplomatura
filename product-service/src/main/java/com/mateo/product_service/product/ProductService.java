package com.mateo.product_service.product;

import com.mateo.product_service.dto.ProductRequestDTO;
import com.mateo.product_service.dto.ProductResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    public List<ProductResponseDTO> getProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado con id: " + id));
        return productMapper.toResponseDTO(product);
    }

    public List<ProductResponseDTO> getProductsByClienteId(Long clienteId) {
        return productRepository.findByClienteId(clienteId).stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

    public ProductResponseDTO addProduct(ProductRequestDTO dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toResponseDTO(productRepository.save(product));
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado con id: " + id));
        product.setClienteId(dto.clienteId());
        product.setTipo(dto.tipo());
        product.setMontoAsociado(dto.montoAsociado());
        product.setActivo(dto.activo());
        return productMapper.toResponseDTO(productRepository.save(product));
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
