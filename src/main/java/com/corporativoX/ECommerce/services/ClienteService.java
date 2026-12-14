package com.corporativoX.ECommerce.services;

import com.corporativoX.ECommerce.dtos.ClienteRequestDTO;
import com.corporativoX.ECommerce.dtos.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {

    List<ClienteResponseDTO> obtenerTodos();

    ClienteResponseDTO obtenerPorId(Integer id);

    ClienteResponseDTO guardar(ClienteRequestDTO dto);

    void eliminar(Integer id);
}
