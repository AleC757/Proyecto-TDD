
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class AppPlataformaTest {
    @Test
    public void test1(@TempDir Path directorio) throws IOException {
        Path archivo = directorio.resolve("estudiantes.txt");
        LecturaEscritura persistencia = new LecturaEscritura(archivo);
        persistencia.guardar(new Estudiante("Ana", "ana@mail.com"));

        AppPlataforma app = AppPlataforma.iniciar(archivo);

        assertEquals("Ana", app.iniciarSesion("ana@mail.com").getNombre());
    }

    @Test
    public void testIniciarSesionRecuperaAlEstudianteConSuProgreso() throws IOException {
        // Arrange
        Tema grafos = new Tema("Grafos");
        Leccion bfs = new Leccion("BFS", "Búsqueda en anchura");
        grafos.agregarLeccion(bfs);
        grafos.agregarLeccion(new Leccion("DFS", "Búsqueda en profundidad"));

        Estudiante ana = new Estudiante("Ana", "ana@mail.com");
        ana.completarLeccion(bfs);
        Estudiante luis = new Estudiante("Luis", "luis@mail.com");

        RepositorioEstudiantes repositorio = mock(RepositorioEstudiantes.class);
        when(repositorio.cargar()).thenReturn(List.of(luis, ana));
        AppPlataforma app = new AppPlataforma(repositorio);

        // Act
        Estudiante recuperada = app.iniciarSesion("ana@mail.com");

        // Assert
        assertNotNull(recuperada, "La aplicación debe recuperar la cuenta de Ana");
        assertEquals("ana@mail.com", recuperada.getCorreo());
        assertEquals(50, recuperada.getProgreso(grafos));
        verify(repositorio).cargar();
    }
}
