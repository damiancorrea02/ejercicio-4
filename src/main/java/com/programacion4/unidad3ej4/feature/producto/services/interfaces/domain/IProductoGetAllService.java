package com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain;

import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface IProductoGetAllService {
    List<ProductoResponseDto> getAll();
}
