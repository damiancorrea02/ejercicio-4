package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoGetAllService;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductoGetAllService implements IProductoGetAllService {

    @Override
    public List<ProductoResponseDto> getAll() {

        return ProductoCreateService.getProductos().stream()
                .filter(p -> !p.isEstaEliminado())
                .map(ProductoMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}