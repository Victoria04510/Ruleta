package modelo;

public class Usuario {
    private String username;
    private String password;
    private String nombre;
    private int saldo; // NUEVO: Atributo para el saldo

    // CONSTRUCTOR CON PARÁMETROS (para registro)
    public Usuario(String username, String password, String nombre) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.saldo = 1000; // Saldo inicial
    }

    // GETTERS
    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSaldo() {
        return saldo;
    }

    // SETTER (con validación de nombre)
    public boolean setNombre(String nuevoNombre) {
        if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
            this.nombre = nuevoNombre.trim();
            return true;
        }
        return false;
    }

    // MÉTODO DE NEGOCIO: Depositar/Recargar
    public boolean depositar(int monto) {
        if (monto > 0) {
            this.saldo += monto;
            return true;
        }
        return false;
    }

    // MÉTODO DE NEGOCIO: Retirar/Apostar
    public boolean retirar(int monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    // MÉTODO DE NEGOCIO: Acreditar ganancia (solo la ganancia neta)
    public void ganar(int montoGanado) {
        this.saldo += montoGanado;
    }

    // Verificación
    public boolean validarCredenciales(String u, String p) {
        return this.username.equals(u) && this.password.equals(p);
    }
}