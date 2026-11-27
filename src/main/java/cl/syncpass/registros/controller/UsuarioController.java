package cl.syncpass.registros.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.syncpass.registros.dto.UsuarioRequest;
import cl.syncpass.registros.dto.UsuarioResponse;
import cl.syncpass.registros.mapper.UsuarioMapper;
import cl.syncpass.registros.model.Usuario;
import cl.syncpass.registros.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/autenticacion")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioServ;
    private final UsuarioMapper usuarioMap;

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody UsuarioRequest request) {
        Usuario usuario = usuarioServ.registrar(request.nombreUsuario(), request.contrasena(), request.rol());

        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioMap.toResponse(usuario));
    }

    @PostMapping("/login")
    public UsuarioResponse iniciarSesion(@Valid @RequestBody UsuarioRequest request) {
        Usuario usuario = usuarioServ.iniciarSesion(request.nombreUsuario(), request.contrasena(), request.rol());

        return usuarioMap.toResponse(usuario);
    }

}
