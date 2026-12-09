import static org.junit.jupiter.api.Assertions.*;
/*import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;*/
import org.junit.jupiter.api.Test;


public class CatalogoTemaTest
{
    @Test
    public void testAgregarTemaLoIncluyeEnElCatalogo(){
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema tema = new Tema("Grafos");
        catalogo.agregarTema(tema);
        assertAll(
            () -> assertEquals(1, catalogo.getTemas().size()),
            () -> assertTrue(catalogo.getTemas().contains(tema))
        );
    }
    @Test
    public void testSiSeBuscaUnTemaConNombreExistenteSeDevuelveElMismo(){
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema tema = new Tema("Grafos");
        catalogo.agregarTema(tema);
        assertEquals(tema, catalogo.buscarTema("Grafos"));
    }
    @Test
    public void testSiSeBuscaUnTemaConNombreInexistenteDevuelveNulo(){
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema tema = new Tema("Grafos");
        catalogo.agregarTema(tema);
        assertNull(catalogo.buscarTema("Programacion Dinamica"));
    }
    @Test
    public void testAgregarTemasConElMismoNombreAlCatalogoEvitaDuplicados(){
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema tema = new Tema("Grafos");
        Tema tema2 = new Tema("Grafos");
        catalogo.agregarTema(tema);
        catalogo.agregarTema(tema2);
        assertEquals(1, catalogo.getTemas().size());
    }

    @Test
    public void testPrimerTemaEstaDisponibleParaEstudianteNuevo() {
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema complejidad = new Tema("Complejidad");
        complejidad.agregarLeccion(new Leccion("Big O", "Crecimiento del costo de un algoritmo"));
        catalogo.agregarTema(complejidad);
        catalogo.agregarTema(new Tema("Grafos"));
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");

        boolean disponible = catalogo.estaDisponible(complejidad, ana);

        assertTrue(disponible);
    }

    @Test
    public void testSegundoTemaBloqueadoSiElAnteriorEstaIncompleto() {
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema complejidad = new Tema("Complejidad");
        Leccion bigO = new Leccion("Big O", "Crecimiento del costo de un algoritmo");
        complejidad.agregarLeccion(bigO);
        complejidad.agregarLeccion(new Leccion("Complejidad espacial", "Memoria que usa un algoritmo"));
        Tema grafos = new Tema("Grafos");
        catalogo.agregarTema(complejidad);
        catalogo.agregarTema(grafos);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");
        ana.completarLeccion(bigO);

        boolean disponible = catalogo.estaDisponible(grafos, ana);

        assertFalse(disponible);
    }

    @Test
    public void testSegundoTemaSeDesbloqueaAlCompletarElAnterior() {
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema complejidad = new Tema("Complejidad");
        Leccion bigO = new Leccion("Big O", "Crecimiento del costo de un algoritmo");
        Leccion complejidadEspacial = new Leccion("Complejidad espacial", "Memoria que usa un algoritmo");
        complejidad.agregarLeccion(bigO);
        complejidad.agregarLeccion(complejidadEspacial);
        Tema grafos = new Tema("Grafos");
        catalogo.agregarTema(complejidad);
        catalogo.agregarTema(grafos);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");
        ana.completarLeccion(bigO);

        ana.completarLeccion(complejidadEspacial);
        boolean disponible = catalogo.estaDisponible(grafos, ana);

        assertTrue(disponible);
    }

    @Test
    public void testSugiereElPrimerTemaPendiente() {
        CatalogoTemas catalogo = new CatalogoTemas();
        Tema complejidad = new Tema("Complejidad");
        Leccion bigO = new Leccion("Big O", "Crecimiento del costo de un algoritmo");
        complejidad.agregarLeccion(bigO);
        Tema grafos = new Tema("Grafos");
        grafos.agregarLeccion(new Leccion("BFS", "Búsqueda en anchura"));
        catalogo.agregarTema(complejidad);
        catalogo.agregarTema(grafos);
        Estudiante ana = new Estudiante("Ana", "ana@mail.com");
        ana.completarLeccion(bigO);

        Tema sugerido = catalogo.siguienteTema(ana);

        assertSame(grafos, sugerido, "El siguiente tema debe ser Grafos");
    }
}
