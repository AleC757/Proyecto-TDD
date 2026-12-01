import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private String correo;
    private ArrayList<Leccion> leccionesCompletadas;

    public Estudiante(String nombre, String correo) {
        validarTextNoVacio("nombre", nombre);
        validarTextNoVacio("correo", correo);
        validarFormatoDeCorreo(correo);
        this.nombre = nombre;
        this.correo = correo;
        this.leccionesCompletadas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getLeccionesCompletadas() {
        return leccionesCompletadas.size();
    }

    private void validarTextNoVacio(String campo, String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El " + campo + " no puede estar vacio.");
        }
    }

    private void validarFormatoDeCorreo(String correo) {
        if (!correo.contains("@")) {
            throw new IllegalArgumentException("El correo no tiene un formato valido.");
        }
    }

    public void completarLeccion(Leccion leccion) {
        validarLeccion(leccion);
        if (!haCompletado(leccion))
            leccionesCompletadas.add(leccion);
    }

    public boolean haCompletado(Leccion leccion) {
        if (leccion == null)
            return false;
        for (Leccion l : leccionesCompletadas) {
            if (l.getTitulo().equals(leccion.getTitulo())) {
                return true;
            }
        }
        return false;
    }

    private void validarLeccion(Leccion leccion) {
        if (leccion == null) {
            throw new IllegalArgumentException("La leccion no puede ser nula");
        }
    }

    public int getProgreso(Tema tema) {
        int progreso;
        if (tema == null || tema.getLecciones().isEmpty()) {
            progreso = 0;
        } else {
            ArrayList<Leccion> lecciones = tema.getLecciones();
            int completadas = contarLeccionesCompletadas(tema);
            progreso = (completadas * 100) / lecciones.size();
        }
        return progreso;
    }

    private int contarLeccionesCompletadas(Tema tema) {
        int completadas = 0;
        for (Leccion leccion : tema.getLecciones()) {
            if (haCompletado(leccion)) {
                completadas++;
            }
        }
        return completadas;
    }

}
