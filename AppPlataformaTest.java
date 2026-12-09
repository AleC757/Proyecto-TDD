
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;

public class AppPlataformaTest {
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
