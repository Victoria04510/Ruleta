package controlador;

import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class SessionController {

    // LISTA ESTATICA: Almacena todos los usuarios y persiste durante la ejecución.
    private static final List<Usuario> USUARIOS = new ArrayList<>();
    private Usuario usuarioActual;

    static {
        // Inicialización de usuarios hardcoded
        USUARIOS.add(new Usuario("donnie", "donnie123", "Don Donnie"));
        USUARIOS.add(new Usuario("jugador1", "123", "Jugador Pro"));
    }

    // Inicia Sesión
    public boolean iniciarSesion(String u, String p) {
        for (Usuario usuario : USUARIOS) {
            if (usuario.validarCredenciales(u, p)) {
                this.usuarioActual = usuario;
                return true;
            }
        }
        return false;
    }

    // Registra un nuevo usuario
    public boolean registrarUsuario(String u, String p, String n) {
        if (u == null || u.isBlank() || p == null || p.isBlank() || n == null || n.isBlank()) {
            throw new IllegalArgumentException("Todos los campos son requeridos.");
        }

        // Verifica si el usuario ya existe
        for (Usuario uExistente : USUARIOS) {
            if (uExistente.getUsername().equals(u)) {
                return false;
            }
        }

        Usuario nuevoUsuario = new Usuario(u, p, n);
        USUARIOS.add(nuevoUsuario);
        return true;
    }

    public void cerrarSesion() {
        this.usuarioActual = null;
    }

    // MÉTODOS GETTER

    // CORRECCIÓN CLAVE: Devuelve el nombre de usuario (sin el nombre completo)
    public String getUsernameActual() {
        return usuarioActual != null ? usuarioActual.getUsername() : "";
    }

    // Devuelve el nombre completo del usuario para la bienvenida
    public String getNombreUsuario() {
        return usuarioActual != null ? usuarioActual.getNombre() : "Invitado";
    }

    public int getSaldoActual() {
        return usuarioActual != null ? usuarioActual.getSaldo() : 0;
    }

    // Retorna el objeto Usuario activo (usado por RuletaController y VistaHistorial)
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // MÉTODOS DE NEGOCIO DELEGADOS

    public boolean actualizarNombre(String nuevoNombre) {
        // Asumiendo que has implementado el método actualizarInformacion o setNombre en Usuario.java
        // Usamos el setNombre que tenías originalmente
        return usuarioActual != null && usuarioActual.setNombre(nuevoNombre);
    }

    public boolean recargarSaldo(int monto) {
        return usuarioActual != null && usuarioActual.depositar(monto);
    }
}