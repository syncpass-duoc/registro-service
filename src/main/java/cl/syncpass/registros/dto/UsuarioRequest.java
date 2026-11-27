package cl.syncpass.registros.dto;

import cl.syncpass.registros.model.Usuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequest (
    @NotBlank String nombreUsuario,
    @NotBlank String contrasena,
    @NotNull Usuario.Rol rol
) {

}
