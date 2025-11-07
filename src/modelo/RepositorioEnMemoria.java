package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RepositorioEnMemoria implements IRepositorioResultados {

    private final List<Resultado> historial = new ArrayList<>();

    @Override
    public void agregar(Resultado resultado) {
        historial.add(resultado);
    }

    @Override
    public List<Resultado> obtenerTodo() {
        return Collections.unmodifiableList(historial);
    }

    @Override
    public void guardar() {
    }

    @Override
    public void cargar() {
    }
}