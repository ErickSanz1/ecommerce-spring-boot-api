package com.corporativoX.ECommerce.services;

import com.corporativoX.ECommerce.dtos.CategoriaRequestDTO;
import com.corporativoX.ECommerce.dtos.CategoriaResponseDTO;

import java.util.List;

public interface CategoriaService {

    List<CategoriaResponseDTO> obtenerTodas();

    CategoriaResponseDTO obtenerPorId(Integer id);

    CategoriaResponseDTO guardar(CategoriaRequestDTO dto);

    void eliminar(Integer id);
}
