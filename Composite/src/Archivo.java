public class Archivo implements Componente {
    private String nombre;

    public Archivo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public int obtenerTamano() {
        // Un archivo cuenta como 1 elemento
        return 1;
    }

    @Override
    public void mostrar(String indentacion) {
        System.out.println(indentacion + "- Archivo: " + nombre);
    }
}