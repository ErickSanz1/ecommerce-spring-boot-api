package com.corporativoX.ECommerce.mappers;

import com.corporativoX.ECommerce.domain.Categoria;
import com.corporativoX.ECommerce.dtos.CategoriaRequestDTO;
import com.corporativoX.ECommerce.dtos.CategoriaResponseDTO;

public class CategoriaMapper {

    public static Categoria toEntity(CategoriaRequestDTO dto){
        if(dto == null) return null;
        Categoria cat = new Categoria();
        cat.setNombre(dto.getNombre());
        cat.setDescripcion(dto.getDescripcion());

        return cat;
    }

    public static CategoriaResponseDTO toResponseDTO(Categoria entity){
        if(entity == null) return null;
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());

        return dto;
    }
}
