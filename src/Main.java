//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Crear el original
        EnemigoJefe prototipoOriginal = new EnemigoJefe("Señor Oscuro", "Textura_4K_Ultra.png","Aullido_Sombrio.mp3");

        // Usar el registro para gestionar clones
        RegistroDePrototipos registro = new RegistroDePrototipos();
        registro.guardarPrototipo("JefeNivel1", prototipoOriginal);

        // Generar 5 copias y modificar una
        System.out.println("\n--- Generando Clones ---");
        Enemigo[] clones = new Enemigo[5];

        for (int i = 0; i < 5; i++) {
            clones[i] = registro.obtenerClon("JefeNivel1");
        }

        // Modificar el atributo posicion de un clon
        clones[0].setPosicion(100, 250);

        // Demostración de independencia de objetos
        System.out.println("Estado del original:");
        prototipoOriginal.mostrarEstado();

        System.out.println("\nEstado del clon modificado:");
        clones[0].mostrarEstado();

        System.out.println("\nEstado de otro clon:");
        clones[1].mostrarEstado();
    }
}