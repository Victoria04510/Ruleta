package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {
    private String username;
    private String password;
    private String nombre;
    private int saldo;

    // ASOCIACIÓN 1:N: Un usuario tiene una lista de resultados (Historial)
    private final List<Resultado> historial = new ArrayList<>(); // [cite: 270]

    // CONSTRUCTOR
    public Usuario(String username, String password, String nombre) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.saldo = 1000;
    }

    // MÉTODOS DE NEGOCIO Y ACCESO

    // Método para agregar resultados al historial [cite: 271, 274]
    public void agregarResultado(Resultado r) {
        this.historial.add(r);
    }

    // Getter para acceder al historial de forma segura (no modificable) [cite: 201, 276, 277]
    public List<Resultado> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    // ... (El resto de los getters y setters se mantienen igual) ...

    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSaldo() {
        return saldo;
    }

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