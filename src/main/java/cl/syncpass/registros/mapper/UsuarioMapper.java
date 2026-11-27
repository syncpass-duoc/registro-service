package cl.syncpass.registros.mapper;

import org.springframework.stereotype.Component;

import cl.syncpass.registros.dto.UsuarioResponse;
import cl.syncpass.registros.model.Usuario;

@Component
public class UsuarioMapper {

    public UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombreUsuario(),
            usuario.getRol().name()
        );
    }
}
