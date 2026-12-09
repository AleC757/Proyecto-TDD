import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class LecturaEscrituraTest {
    @TempDir
    Path directorioTemporal;

    @Test
    public void testGuardarEstudianteCreaElArchivo() throws IOException {
        // Arrange
        Path archivo = directorioTemporal.resolve("estudiantes.txt");
        LecturaEscritura persistencia = new LecturaEscritura(archivo);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");

        // Act
        persistencia.guardar(ana);

        // Assert
        assertTrue(Files.exists(archivo));
    }

    @Test
    public void test1() throws IOException {
        Path archivo = Files.createFile(directorioTemporal.resolve("estudiantes.txt"));
        LecturaEscritura persistencia = new LecturaEscritura(archivo);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");

        persistencia.guardar(ana);

        assertEquals(List.of("Ana\tana@mail.com"), Files.readAllLines(archivo));
    }

    @Test
    public void testGuardarDosEstudiantesCreaArchivoYConservaAmbasLineas() throws IOException {
        // Arrange
        Path archivo = directorioTemporal.resolve("estudiantes.txt");
        LecturaEscritura persistencia = new LecturaEscritura(archivo);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");
        Estudiante lucia = new Estudiante("Lucía", "lucia@mail.com");

        // Act
        persistencia.guardar(ana);
        persistencia.guardar(lucia);

        // Assert
        List<String> lineasEsperadas = List.of("Ana\tana@mail.com", "Lucía\tlucia@mail.com");
        assertEquals(lineasEsperadas, Files.readAllLines(archivo));
    }
}
