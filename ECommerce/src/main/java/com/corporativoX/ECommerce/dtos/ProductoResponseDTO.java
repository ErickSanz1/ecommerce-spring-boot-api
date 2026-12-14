package com.corporativoX.ECommerce.dtos;

import com.corporativoX.ECommerce.domain.Categoria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {
    private Integer id;
    private String nombre;
    private Double precio;
    private Integer stock;
    private Categoria categoria;
}
