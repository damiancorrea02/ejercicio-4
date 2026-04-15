package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import com.programacion4.unidad3ej4.config.exceptions.BadRequestException;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoPatchRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.models.Categoria;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.repositories.ICategoriaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductoPatchService {

    private final ICategoriaRepository categoriaRepository;

    public ProductoResponseDto patch(Long id, ProductoPatchRequestDto dto){

        Producto producto = new Producto();

        if (producto == null || producto.isEstaEliminado()){
            throw new BadRequestException("El producto no fue encontrado");
        }

        if (dto.getPrecio() != null){
            producto.setPrecio(dto.getPrecio());
        }

        if (dto.getStock() != null){
            producto.setStock(dto.getStock());
        }

        if (dto.getStock() != null){
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new BadRequestException("La categoria no fue encontrada"));

            producto.setCategoria(categoria);
        }
        return ProductoMapper.toResponseDto(producto);
    }
}
