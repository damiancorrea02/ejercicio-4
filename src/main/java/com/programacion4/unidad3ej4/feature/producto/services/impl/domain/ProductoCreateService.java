package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.config.exceptions.BadRequestException;
import com.programacion4.unidad3ej4.feature.producto.models.Categoria;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoExistByNameService;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoCreateService;

import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductoCreateService implements IProductoCreateService {

    private final IProductoExistByNameService productoExistByNameService;

    // ✅ lista en memoria (nombre correcto)
    public static final List<Producto> productos = new ArrayList<>();
    private static Long idCounter = 1L;

    @Override
    public ProductoResponseDto create(ProductoCreateRequestDto dto){

        if (productoExistByNameService.existByName(dto.getNombre())){
            throw new BadRequestException("El nombre del producto ya existe!");
        }

        Categoria categoria = new Categoria();
        categoria.setId(dto.getIdCategoria());

        // ✅ nombre distinto al de la lista
        Producto productoNuevo = ProductoMapper.toEntity(dto, categoria);

        productoNuevo.setId(idCounter++);
        productoNuevo.setEstaEliminado(false);

        // ✅ ahora sí existe
        productos.add(productoNuevo);

        return ProductoMapper.toResponseDto(productoNuevo);
    }

    public static List<Producto> getProductos(){
        return productos;
    }
}