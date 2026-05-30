
public abstract class ControlAcceso {
    // Template
    public final void procesarAcceso(String empleadoId) {
        leerTarjetaRFID(empleadoId); // Paso 1

        boolean tienePermiso = validarPermisos(empleadoId); // Paso 2 variable

        registrarIntentoEnBitacora(empleadoId, tienePermiso); // Paso 3

        if (tienePermiso) {  // Paso 4
            liberarCerrojo();
        } else {
            System.out.println("Acceso Denegado. El cerrojo permanece bloqueado.");
        }
    }

    // Paso 1
    private void leerTarjetaRFID(String empleadoId) {
        System.out.println("Leyendo chip RFID de la tarjeta del empleado: " + empleadoId);
    }

    // Paso 2 variable
    protected abstract boolean validarPermisos(String empleadoId);

    // Paso 3
    private void registrarIntentoEnBitacora(String empleadoId, boolean exitoso) {
        String estado = exitoso ? "Concedido" : "Rechazado";
        System.out.println("Auditoría guardada: Empleado " + empleadoId + " | Estado: " + estado);
    }

    // Paso 4
    private void liberarCerrojo() {
        System.out.println("Cerrojo liberado. Puede pasar");
    }
}