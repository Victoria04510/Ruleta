package controlador;

import modelo.Usuario;
import java.io.*; // Importaciones para manejo de archivos
import java.util.ArrayList;
import java.util.List;

public class SessionController {

    private static final String ARCHIVO_USUARIOS = "usuarios.dat";
    private final List<Usuario> usuarios;
    private Usuario usuarioActual;

    // CONSTRUCTOR MODIFICADO: Ahora carga los usuarios desde el archivo.
    public SessionController() {
        this.usuarios = cargarUsuarios();
        // Si no existen usuarios cargados, se añade uno de prueba para facilitar
        // el inicio si es la primera vez que se ejecuta el programa.
        if (this.usuarios.isEmpty()) {
            System.out.println("--- LOG: No se encontraron usuarios. Inicializando usuario de prueba.");
            this.usuarios.add(new Usuario("donnie", "donnie123", "Don Donnie"));
        }
    }

    /**
     * Intenta cargar la lista de usuarios desde el archivo ARCHIVO_USUARIOS.
     * Si el archivo no existe o hay un error, devuelve una lista vacía.
     * @return Lista de usuarios cargada o una nueva lista vacía.
     */
    private List<Usuario> cargarUsuarios() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_USUARIOS))) {
            // Se lee el objeto (la lista) desde el archivo
            return (List<Usuario>) ois.readObject();
        } catch (FileNotFoundException e) {
            // Esto es normal si es la primera ejecución
            System.out.println("--- LOG: Archivo de usuarios no encontrado, iniciando lista vacía.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda la lista actual de usuarios en el disco utilizando serialización.
     * Este método debe llamarse al registrar un nuevo usuario o al cerrar la aplicación.
     */
    public void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_USUARIOS))) {
            // Se escribe el objeto (la lista) al archivo
            oos.writeObject(this.usuarios);
            System.out.println("--- LOG: Usuarios guardados exitosamente en " + ARCHIVO_USUARIOS);
        } catch (IOException e) {
            System.err.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    // El bloque static {} de usuarios hardcoded ha sido ELIMINADO.

    // Inicia Sesión
    public boolean iniciarSesion(String u, String p) {
        for (Usuario usuario : usuarios) { // Usa la lista de instancia, no la estática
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
        for (Usuario uExistente : usuarios) { // Usa la lista de instancia
            if (uExistente.getUsername().equals(u)) {
                return false;
            }
        }

        Usuario nuevoUsuario = new Usuario(u, p, n);
        usuarios.add(nuevoUsuario); // Añade a la lista de instancia
        guardarUsuarios(); // GUARDA INMEDIATAMENTE AL REGISTRAR
        return true;
    }

    public void cerrarSesion() {
        // Se añade guardar los datos al cerrar sesión
        guardarUsuarios();
        this.usuarioActual = null;
    }

    // MÉTODOS GETTER
    // ... (Getters se mantienen iguales, pero ahora usan la lista 'usuarios' de instancia) ...

    public String getUsernameActual() {
        return usuarioActual != null ? usuarioActual.getUsername() : "";
    }

    public String getNombreUsuario() {
        return usuarioActual != null ? usuarioActual.getNombre() : "Invitado";
    }

    public int getSaldoActual() {
        return usuarioActual != null ? usuarioActual.getSaldo() : 0;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // MÉTODOS DE NEGOCIO DELEGADOS

    public boolean actualizarNombre(String nuevoNombre) {
        boolean actualizado = usuarioActual != null && usuarioActual.setNombre(nuevoNombre);
        if (actualizado) {
            guardarUsuarios(); // GUARDA DESPUÉS DE LA ACTUALIZACIÓN
        }
        return actualizado;
    }

    public boolean recargarSaldo(int monto) {
        boolean recargado = usuarioActual != null && usuarioActual.depositar(monto);
        if (recargado) {
            guardarUsuarios(); // GUARDA DESPUÉS DE LA RECARGA
        }
        return recargado;
    }
}