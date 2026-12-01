import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EstudianteTest {
    @Test
    public void testCrearEstudianteConDatosValidos() {
        String nombre = "Ana";
        String correo = "ana@mail.com";

        Estudiante estudiante = new Estudiante(nombre, correo);

        assertEquals("Ana", estudiante.getNombre());
        assertEquals("ana@mail.com", estudiante.getCorreo());
        assertEquals(0, estudiante.getLeccionesCompletadas());
    }

    @Test
    public void testNombreVacioLanzaExcepcion() {
        String nombre = "";
        String correo = "ana@mail.com";

        assertThrows(IllegalArgumentException.class, () -> {
            new Estudiante(nombre, correo);
        });
    }

    @Test
    public void testFormatoDeCorreoInvalidoLanzaExcepcion() {
        String nombre = "Ana";
        String correo = "ana.mail.com";
        assertThrows(IllegalArgumentException.class, () -> {
            new Estudiante(nombre, correo);
        });
    }

    @Test
    public void testCompletarLeccionQuedaRegistrada() {
        Estudiante estudiante = new Estudiante("Ana", "ana@mail.com");
        Leccion bfs = new Leccion("BFS", "Breadth-First Search");

        estudiante.completarLeccion(bfs);
        assertTrue(estudiante.haCompletado(bfs));
    }

    @Test
    public void testCompletarMismaLeccionCuentaUnaVez() {
        Estudiante estudiante = new Estudiante("Ana", "ana@mail.com");
        Leccion bfs = new Leccion("BFS", "Breadth-First Search");

        estudiante.completarLeccion(bfs);
        estudiante.completarLeccion(bfs);
        assertEquals(1, estudiante.getLeccionesCompletadas());
    }

    @Test
    public void testComprobarProgreso() {
        Estudiante estudiante = new Estudiante("Ana", "ana@mail.com");
        Leccion bfs = new Leccion("BFS", "Breadth-First Search");
        Leccion dfs = new Leccion("DFS", "Depth-First Search");
        Tema tema = new Tema("Grafos");
        tema.agregarLeccion(bfs);
        tema.agregarLeccion(dfs);
        estudiante.completarLeccion(dfs);
        assertEquals(50, estudiante.getProgreso(tema));
    }

    @Test
    public void testProgresoDeTemasSinLeccionesEsCero() {
        Estudiante estudiante = new Estudiante("Ana", "ana@mail.com");
        Tema tema = new Tema("Cero");
        assertEquals(0, estudiante.getProgreso(tema));
    }

}
