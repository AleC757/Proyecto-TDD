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
    public void test1() throws IOException {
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
    public void testGuardarEstudianteEscribeSuLinea() throws IOException {
        Path archivo = Files.createFile(directorioTemporal.resolve("estudiantes.txt"));
        LecturaEscritura persistencia = new LecturaEscritura(archivo);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");

        persistencia.guardar(ana);

        assertEquals(List.of("Ana\tana@mail.com"), Files.readAllLines(archivo));
    }

    @Test
    public void testCargarRecreaDosEstudiantes() throws IOException {
        Path archivo = directorioTemporal.resolve("estudiantes.txt");
        Files.write(archivo, List.of("Ana\tana@mail.com", "Luis\tluis@mail.com"));

        List<Estudiante> estudiantes = new LecturaEscritura(archivo).cargar();

        assertEquals(2, estudiantes.size());
        assertEquals("Ana", estudiantes.get(0).getNombre());
        assertEquals("ana@mail.com", estudiantes.get(0).getCorreo());
        assertEquals("Luis", estudiantes.get(1).getNombre());
        assertEquals("luis@mail.com", estudiantes.get(1).getCorreo());
    }

    @Test
    public void testCargarArchivoInexistenteDevuelveListaVacia() throws IOException {
        Path archivo = directorioTemporal.resolve("inexistente.txt");

        assertTrue(new LecturaEscritura(archivo).cargar().isEmpty());
    }

    @Test
    public void testCargarOmiteLineasInvalidas() throws IOException {
        Path archivo = directorioTemporal.resolve("estudiantes.txt");
        Files.write(archivo, List.of("Incompleta", "Ana\tana@mail.com", "Luis\t",
                "Eva\tcorreo-invalido", "Omar\tomar@mail.com\textra", "Lia\tlia@mail.com"));

        List<Estudiante> estudiantes = new LecturaEscritura(archivo).cargar();

        assertEquals(List.of("ana@mail.com", "lia@mail.com"),
                estudiantes.stream().map(Estudiante::getCorreo).toList());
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
