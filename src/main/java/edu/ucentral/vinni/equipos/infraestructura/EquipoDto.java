package edu.ucentral.vinni.equipos.infraestructura;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

public record EquipoDto(
        @NotBlank String nombre,
        @Size(min = 5) String direccion
         ) {
}
