package com.corporativoX.ECommerce.services;

import com.corporativoX.ECommerce.dtos.PedidoRequestDTO;
import com.corporativoX.ECommerce.dtos.PedidoResponseDTO;

import java.util.List;

public interface PedidoService {

    List<PedidoResponseDTO> obtenerTodos();

    PedidoResponseDTO obtenerPorId(Integer id);

    PedidoResponseDTO guardar(PedidoRequestDTO dto);

    void eliminar(Integer id);
}
