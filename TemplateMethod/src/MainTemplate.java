public class MainTemplate {
    public static void main(String[] args) {

        // Controladores de acceso
        ControlAcceso controlOficina = new AccesoOficinaEstandar();
        ControlAcceso controlDataCenter = new AccesoDataCenter();

        // Intento de entrada a la Oficina Estándar
        System.out.println("Caso 1: Intenta entrar a la oficina estándar");
        controlOficina.procesarAcceso("Activo");

        // Intento de entrada al Data Center
        System.out.println("Caso 2: Intenta entrar al data center");
        controlDataCenter.procesarAcceso("Activo");
    }
}