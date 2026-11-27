package cl.syncpass.registros.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.syncpass.registros.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByNombreUsuario(String nombreUsuario); // esto evita duplicados

    boolean existsByNombreUsuario(String nombreUsuario); // esto para iniciar sesion
}

