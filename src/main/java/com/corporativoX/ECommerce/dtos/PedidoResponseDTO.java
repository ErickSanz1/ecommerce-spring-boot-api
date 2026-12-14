package com.corporativoX.ECommerce.dtos;

import com.corporativoX.ECommerce.domain.Cliente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponseDTO {
    private Integer id;
    private LocalDateTime fecha;
    private Double total;
    private Cliente cliente;
}
