package com.corporativoX.ECommerce.services;

import com.corporativoX.ECommerce.dtos.ProductoRequestDTO;
import com.corporativoX.ECommerce.dtos.ProductoResponseDTO;

import java.util.List;

public interface ProductoService {

    List<ProductoResponseDTO> obtenerTodos();

    ProductoResponseDTO obtenerPorId(Integer id);

    ProductoResponseDTO guardar(ProductoRequestDTO dto);

    void eliminar(Integer id);
}
