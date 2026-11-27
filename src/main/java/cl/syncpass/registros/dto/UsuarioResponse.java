package cl.syncpass.registros.dto;

public record UsuarioResponse (
    Long id,
    String nombreUsuario,
    String rol
) {

}
