package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private String nombre;
    private int saldo;

    private transient IRepositorioResultados repositorioHistorial;
    private final List<Resultado> historial = new ArrayList<>();
    public Usuario(String username, String password, String nombre) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.saldo = 1000;
    }

    public void setRepositorioHistorial(IRepositorioResultados repositorio) {
        this.repositorioHistorial = repositorio;
    }

    public void agregarResultado(Resultado r) {
        if (repositorioHistorial != null) {
            this.repositorioHistorial.agregar(r);
        } else {
            historial.add(r);
        }
    }

    public List<Resultado> getHistorial() {
        if (repositorioHistorial != null) {
            return this.repositorioHistorial.obtenerTodo();
        }
        return Collections.unmodifiableList(historial);
    }

    public IRepositorioResultados getRepositorioHistorial() {
        return repositorioHistorial;
    }

    public String getUsername() { return username; }
    public String getNombre() { return nombre; }
    public int getSaldo() { return saldo; }

    public boolean setNombre(String nuevoNombre) {
        if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
            this.nombre = nuevoNombre.trim();
            return true;
        }
        return false;
    }

    public boolean depositar(int monto) {
        if (monto > 0) {
            this.saldo += monto;
            return true;
        }
        return false;
    }

    public boolean retirar(int monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    public void ganar(int montoGanado) {
        this.saldo += montoGanado;
    }

    public boolean validarCredenciales(String u, String p) {
        return this.username.equals(u) && this.password.equals(p);
    }
}