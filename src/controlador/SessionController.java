package controlador;
import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class SessionController {

    private static final List<Usuario> USUARIOS = new ArrayList<>();
    private Usuario usuarioActual;

    static {
        USUARIOS.add(new Usuario("donnie", "donnie123", "Don Donnie"));
        USUARIOS.add(new Usuario("jugador1", "123", "Jugador Pro"));
    }

    public boolean iniciarSesion(String u, String p) {
        for (Usuario usuario : USUARIOS) {
            if (usuario.validarCredenciales(u, p)) {
                this.usuarioActual = usuario;
                return true;
            }
        }
        return false;
    }

    public boolean registrarUsuario(String u, String p, String n) {
        if (u == null || u.isBlank() || p == null || p.isBlank() || n == null || n.isBlank()) {
            throw new IllegalArgumentException("Todos los campos son requeridos.");
        }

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

    public int getSaldoActual() {
        return usuarioActual != null ? usuarioActual.getSaldo() : 0;
    }

    public String getNombreUsuario() {
        return usuarioActual != null ? usuarioActual.getNombre() : "Invitado";
    }

    public String getUsernameActual() {
        return usuarioActual != null ? usuarioActual.getUsername() : "";
    }

    public boolean actualizarNombre(String nuevoNombre) {
        return usuarioActual != null && usuarioActual.setNombre(nuevoNombre);
    }

    public boolean recargarSaldo(int monto) {
        return usuarioActual != null && usuarioActual.depositar(monto);
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
}