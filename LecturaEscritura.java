import java.io.IOException;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.ArrayList;

public class LecturaEscritura implements RepositorioEstudiantes {
    private final Path archivo;

    public LecturaEscritura() {
        this(Path.of(System.getProperty("user.home"), "Documents", "estudiantes.txt"));
    }

    public LecturaEscritura(Path archivo) {
        this.archivo = archivo;
    }

    public void guardar(Estudiante estudiante) throws IOException {
        String linea = estudiante.getNombre() + "\t" + estudiante.getCorreo();
        Path directorio = archivo.getParent();
        if (directorio != null) {
            Files.createDirectories(directorio);
        }
        Files.write(archivo, List.of(linea), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    @Override
    public List<Estudiante> cargar() throws IOException {
        List<Estudiante> estudiantes = new ArrayList<>();
        try (BufferedReader lector = Files.newBufferedReader(archivo)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] campos = linea.split("\\t", -1);
                if (campos.length != 2) {
                    continue;
                }
                try {
                    estudiantes.add(new Estudiante(campos[0], campos[1]));
                } catch (IllegalArgumentException ignorada) {
                    // Una fila con datos invalidos no impide cargar las demas.
                }
            }
        } catch (NoSuchFileException ignorada) {
            return List.of();
        }
        return estudiantes;
    }
}
