import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class LecturaEscritura {
    private final Path archivo;

    public LecturaEscritura(Path archivo) {
        this.archivo = archivo;
    }

    public void guardar(Estudiante estudiante) throws IOException {
        String linea = estudiante.getNombre() + "\t" + estudiante.getCorreo();
        Files.write(archivo, List.of(linea), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
