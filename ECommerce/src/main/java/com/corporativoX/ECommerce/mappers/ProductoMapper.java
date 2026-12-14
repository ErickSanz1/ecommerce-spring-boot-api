package com.corporativoX.ECommerce.mappers;

import com.corporativoX.ECommerce.domain.Producto;
import com.corporativoX.ECommerce.dtos.ProductoRequestDTO;
import com.corporativoX.ECommerce.dtos.ProductoResponseDTO;

public class ProductoMapper {

    public static Producto toEntity(ProductoRequestDTO dto){
        if(dto == null) return null;
        Producto prod = new Producto();
        prod.setNombre(dto.getNombre());
        prod.setPrecio(dto.getPrecio());
        prod.setStock(dto.getStock());

        return prod;
    }

    public static ProductoResponseDTO toResponseDTO(Producto entity){
        if(entity == null) return null;
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setPrecio(entity.getPrecio());
        dto.setStock(entity.getStock());
        dto.setCategoria(entity.getCategoria());

        return dto;
    }
}
