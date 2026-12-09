import java.io.IOException;
import java.util.List;

public interface RepositorioEstudiantes {
    List<Estudiante> cargar() throws IOException;
}
