package com.corporativoX.ECommerce.mappers;

import com.corporativoX.ECommerce.domain.Pedido;
import com.corporativoX.ECommerce.dtos.PedidoRequestDTO;
import com.corporativoX.ECommerce.dtos.PedidoResponseDTO;

public class PedidoMapper {

    public static Pedido toEntity(PedidoRequestDTO dto){
        if(dto == null) return null;
        Pedido pedido = new Pedido();
        pedido.setTotal(dto.getTotal());

        return pedido;
    }

    public static PedidoResponseDTO toResponseDTO(Pedido entity){
        if(entity == null) return null;
        PedidoResponseDTO dto = new PedidoResponseDTO();
        dto.setId(entity.getId());
        dto.setFecha(entity.getFecha());
        dto.setTotal(entity.getTotal());
        dto.setCliente(entity.getCliente());

        return dto;
    }
}
