package controlador;

import modelo.Usuario;
import modelo.IRepositorioResultados;
import modelo.RepositorioArchivo;
import modelo.RepositorioEnMemoria;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SessionController {

    private static final String ARCHIVO_USUARIOS = "usuarios.dat";
    private final List<Usuario> usuarios;
    private Usuario usuarioActual;

    public SessionController() {
        this.usuarios = cargarUsuarios();

        reinicializarRepositorios();

        if (this.usuarios.isEmpty()) {
            System.out.println("--- LOG: No se encontraron usuarios. Inicializando usuario de prueba.");
            Usuario donnie = new Usuario("donnie", "donnie123", "Don Donnie");
            donnie.setRepositorioHistorial(crearRepositorioPorDefecto(donnie.getUsername()));
            this.usuarios.add(donnie);
        }
    }

    private IRepositorioResultados crearRepositorioPorDefecto(String username) {
        return new RepositorioArchivo(username);

    }

    private void reinicializarRepositorios() {
        for (Usuario usuario : usuarios) {
            IRepositorioResultados repo = crearRepositorioPorDefecto(usuario.getUsername());
            usuario.setRepositorioHistorial(repo);
            repo.cargar();
        }
    }



    private List<Usuario> cargarUsuarios() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_USUARIOS))) {
            return (List<Usuario>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("--- LOG: Archivo de usuarios no encontrado, iniciando lista vacía.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
            return new ArrayList<>();
        }
    }


    public void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_USUARIOS))) {

            for (Usuario usuario : usuarios) {
                if (usuario.getRepositorioHistorial() != null) {
                    usuario.getRepositorioHistorial().guardar();
                }
            }

            oos.writeObject(this.usuarios);
            System.out.println("--- LOG: Usuarios y sus historiales guardados exitosamente.");
        } catch (IOException e) {
            System.err.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    public boolean iniciarSesion(String u, String p) {
        for (Usuario usuario : usuarios) {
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

        for (Usuario uExistente : usuarios) {
            if (uExistente.getUsername().equals(u)) {
                return false;
            }
        }

        Usuario nuevoUsuario = new Usuario(u, p, n);
        nuevoUsuario.setRepositorioHistorial(crearRepositorioPorDefecto(u));

        usuarios.add(nuevoUsuario);
        guardarUsuarios();
        return true;
    }

    public void cerrarSesion() {
        guardarUsuarios();
        this.usuarioActual = null;
    }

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

    public boolean actualizarNombre(String nuevoNombre) {
        boolean actualizado = usuarioActual != null && usuarioActual.setNombre(nuevoNombre);
        if (actualizado) {
            guardarUsuarios();
        }
        return actualizado;
    }

    public boolean recargarSaldo(int monto) {
        boolean recargado = usuarioActual != null && usuarioActual.depositar(monto);
        if (recargado) {
            guardarUsuarios();
        }
        return recargado;
    }
}