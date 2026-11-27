package cl.syncpass.registros.exception;

public class UsuarioExistente extends RuntimeException {
    
    public UsuarioExistente(String mensaje) {
        super(mensaje);
    }
}
