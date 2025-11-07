package modelo;
import java.util.List;
public interface IRepositorioResultados {
    void agregar(Resultado resultado);
    List<Resultado> obtenerTodo();
    void guardar();
    void cargar();
}