package cl.syncpass.registros.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest (
    @NotBlank String nombreUsuario,
    @NotBlank String contrasena
) {

}
