import java.io.IOException;

public class AppPlataforma {
    private final RepositorioEstudiantes repositorio;

    public AppPlataforma(RepositorioEstudiantes repositorio) {
        this.repositorio = repositorio;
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
