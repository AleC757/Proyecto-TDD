import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class AppPlataforma {
    private final RepositorioEstudiantes repositorio;

    public AppPlataforma(RepositorioEstudiantes repositorio) {
        this.repositorio = repositorio;
    }

    public static AppPlataforma iniciar(Path archivo) throws IOException {
        return iniciarDesde(new LecturaEscritura(archivo));
    }

    public static AppPlataforma iniciar() throws IOException {
        return iniciarDesde(new LecturaEscritura());
    }

    private static AppPlataforma iniciarDesde(LecturaEscritura persistencia) throws IOException {
        List<Estudiante> estudiantes = persistencia.cargar();
        return new AppPlataforma(() -> estudiantes);
    }

    public Estudiante iniciarSesion(String correo) throws IOException {
        for (Estudiante estudiante : repositorio.cargar()) {
            if (estudiante.getCorreo().equals(correo)) {
                return estudiante;
            }
        }
        return null;
    }
}
