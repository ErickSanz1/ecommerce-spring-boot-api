package com.corporativoX.ECommerce.mappers;

import com.corporativoX.ECommerce.domain.Cliente;
import com.corporativoX.ECommerce.dtos.ClienteRequestDTO;
import com.corporativoX.ECommerce.dtos.ClienteResponseDTO;

public class ClienteMapper {

    public static Cliente toEntity(ClienteRequestDTO dto){
        if(dto == null) return null;
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());

        return cliente;
    }

    public static ClienteResponseDTO toResponseDTO(Cliente entity){
        if(entity == null) return null;
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());

        return dto;
    }
}
