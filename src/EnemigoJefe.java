public class EnemigoJefe implements Enemigo {
    private String nombre;
    private String textura;
    private String sonido;
    private int[] posicion = new int[2];

    public EnemigoJefe(String nombre, String textura, String sonido) {
        this.nombre = nombre;
        this.textura = textura;
        this.sonido = sonido;
        this.posicion[0] = 0;
        this.posicion[1] = 0;
        System.out.println("--- Cargando recursos pesados para: " + nombre + " ---");
    }

    @Override
    public Enemigo clonar() {
        try {
            EnemigoJefe clon = (EnemigoJefe) super.clone();
            clon.posicion = this.posicion.clone();
            return clon;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public void setPosicion(int x, int y) {
        this.posicion[0] = x;
        this.posicion[1] = y;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Jefe: " + nombre + " | Posición: [" + posicion[0] + ", " + posicion[1] + "]");
    }
}
