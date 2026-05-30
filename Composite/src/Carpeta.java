import java.util.ArrayList;
import java.util.List;

public class Carpeta implements Componente {
    private String nombre;

    private List<Componente> hijos;

    public Carpeta(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
    }

    public void agregar(Componente componente) {
        hijos.add(componente);
    }

    @Override
    public int obtenerTamano() {
        int tamanoTotal = 1; // Contamos 1 por el directorio en sí mismo

        // Recursividad delegada: El directorio le pide el tamaño a sus hijos
        for (Componente hijo : hijos) {
            tamanoTotal += hijo.obtenerTamano();
        }
        return tamanoTotal;
    }

    @Override
    public void mostrar(String indentacion) {
        System.out.println(indentacion + "+ Directorio: " + nombre);
        for (Componente hijo : hijos) {
            hijo.mostrar(indentacion + "  ");
        }
    }
}