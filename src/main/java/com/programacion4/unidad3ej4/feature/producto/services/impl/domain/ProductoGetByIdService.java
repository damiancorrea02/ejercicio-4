package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.config.exceptions.BadRequestException;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoGetByIdService;

@Service
public class ProductoGetByIdService implements IProductoGetByIdService {

    @Override
    public ProductoResponseDto getById(Long id) {

        Producto producto = ProductoCreateService.getProductos().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (producto == null || producto.isEstaEliminado()) {
            throw new BadRequestException("Producto no encontrado");
        }

        return ProductoMapper.toResponseDto(producto);
    }
}