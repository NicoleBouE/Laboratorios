
public class AccesoOficinaEstandar extends ControlAcceso {

    @Override
    protected boolean validarPermisos(String empleadoId) {
        System.out.println("Validando Data Center...\n");

        // Simulación de biometría o PIN
        System.out.println("Ingrese PIN numérico de seguridad de 4 dígitos:");

        String pinIngresado = "1111";
        System.out.println("Código ingresado: " + pinIngresado);

        if ("1111".equals(pinIngresado)) {
            System.out.println("Código PIN verificado con éxito.");
            return true;
        } else {
            System.out.println("Código PIN INCORRECTO.");
            return false;
        }
    }
}