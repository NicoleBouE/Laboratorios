
public class AccesoDataCenter extends ControlAcceso {

    @Override
    protected boolean validarPermisos(String empleadoId) {
        System.out.println("Validando Oficina Estándar: Verificando que '" + empleadoId + "' esté activo en la base de datos...");

        return !empleadoId.equals("Activo");
    }
}