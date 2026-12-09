    import static org.junit.jupiter.api.Assertions.*;
/*import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;*/
import org.junit.jupiter.api.Test;
import java.util.List;

public class TemaTest {
    @Test
    public void testTemaRecienCreadoNoTieneLecciones() {
        Tema tema = new Tema("Grafos");
        assertAll(
                () -> assertEquals("Grafos", tema.getNombre()),
                () -> assertTrue(tema.getLecciones().isEmpty()));
    }

    @Test
    public void testNombreVacioLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Tema(""));
    }

    @Test
    public void testNombreNullLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Tema(null));
    }

    @Test
    public void testNombreSeGuardaSinEspaciosEnLosBordes() {
        Tema tema = new Tema(" Grafos ");
        assertEquals("Grafos", tema.getNombre());
    }

    @Test
    public void testAgregarLeccionLaIncluyeEnLaLista() {
        Tema tema = new Tema("Grafos");
        Leccion leccion = new Leccion("BFS", "BFS significa Breadth-First Search");
        tema.agregarLeccion(leccion);
        assertAll(
                () -> assertEquals(1, tema.getLecciones().size()),
                () -> assertTrue(tema.getLecciones().contains(leccion)));
    }

    @Test
    public void testAgregarLeccionNullLanzaExcepcion() {
  
        Tema tema = new Tema("Grafos");
        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            ()-> tema.agregarLeccion(null));
        assertEquals("La leccion no puede estar vacia", excepcion.getMessage());
    }

    @Test
    public void testAgregarLeccionRepetida() {
        Tema tema = new Tema("Grafos");
        Leccion bfs = new Leccion("BFS", "BFS significa Breadth-First Search");
        tema.agregarLeccion(bfs);
        tema.agregarLeccion(bfs);
        assertEquals(1, tema.getLecciones().size());
    }



}
