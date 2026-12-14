package com.corporativoX.ECommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacio.")
    private String nombre;

    @NotBlank(message = "El email no puede estar vacio.")
    private String email;

    @NotBlank(message = "El telefono no puede estar vacio.")
    private String telefono;
}
