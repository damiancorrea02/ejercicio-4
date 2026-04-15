package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import com.programacion4.unidad3ej4.config.exceptions.BadRequestException;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoDeleteService;
import org.springframework.stereotype.Service;

@Service

public class ProductoDeleteService implements IProductoDeleteService {

    @Override
    public void delete(Long id){
        Producto producto = ProductoCreateService.getProductos().stream()
                .filter(p -> p.getId() != null && p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (producto == null || producto.isEstaEliminado()){
            throw new BadRequestException("EL producto no fue encontrado");
        }
        producto.setEstaEliminado(true);
    }
}
