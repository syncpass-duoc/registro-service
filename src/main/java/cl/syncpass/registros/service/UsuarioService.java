package cl.syncpass.registros.service;

import java.util.Locale;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cl.syncpass.registros.model.Usuario;
import cl.syncpass.registros.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passEncoder;


    public Usuario registrar(String nombreUsuario, String contrasena) {

        if (nombreUsuario == null || nombreUsuario.isBlank() || contrasena == null || contrasena.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario y contraseña son obligatorios!");
        }

        String nombre = nombreUsuario.trim().toLowerCase(Locale.ROOT);

        if (usuarioRepo.existsByNombreUsuario(nombreUsuario)) {
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }

        Usuario usuario = new Usuario(nombre, passEncoder.encode(contrasena), Usuario.Rol.ASISTENTE);

        return usuarioRepo.save(usuario);
    }

    public Usuario iniciarSesion(String nombreUsuario, String contrasena) {

        String nombre = nombreUsuario.trim().toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepo.findByNombreUsuario(nombre).orElseThrow(() -> new BadCredentialsException("Credencial Invalida"));

        if (!passEncoder.matches(contrasena, usuario.getContrasenaHash())) {
            throw new BadCredentialsException("Credencial Invalida");
        }

        return usuario;
    }
}
