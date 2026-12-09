import java.util.ArrayList;
public class CatalogoTemas
{
    private ArrayList<Tema>catalogoTemas;
    public CatalogoTemas(){
        this.catalogoTemas=new ArrayList<>();
    }
    public ArrayList<Tema> getTemas(){
        return catalogoTemas;
    }
    public Tema buscarTema(String nombre){
        return buscarTema(0, nombre);
    }
    private Tema buscarTema(int indice, String nombre){
        Tema encontrar=null;
        if(indice>=0 && indice<catalogoTemas.size()){
            if(catalogoTemas.get(indice).getNombre().equals(nombre)){
                encontrar = catalogoTemas.get(indice);
            }
            else{
                encontrar = buscarTema(indice+1, nombre);
            }
        }
        return encontrar;
    }
    public void agregarTema(Tema tema){
        if(tema == null){
            throw new IllegalArgumentException("El tema no puede ser nulo");
        }
        if (buscarTema(0, tema.getNombre())==null){
            catalogoTemas.add(tema);
        }
    }

    public boolean estaDisponible(Tema tema, Estudiante estudiante) {
        int indice = catalogoTemas.indexOf(tema);
        if (indice <= 0) {
            return indice == 0;
        }

        Tema temaAnterior = catalogoTemas.get(indice - 1);
        return estudiante != null && estudiante.getProgreso(temaAnterior) == 100;
    }

    public Tema siguienteTema(Estudiante estudiante) {
        if (estudiante == null) {
            return null;
        }

        for (Tema tema : catalogoTemas) {
            if (estudiante.getProgreso(tema) < 100) {
                return tema;
            }
        }
        return null;
    }
}
