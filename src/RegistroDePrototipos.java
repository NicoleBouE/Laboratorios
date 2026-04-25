import java.util.HashMap;
import java.util.Map;

public class RegistroDePrototipos {
    private Map<String, Enemigo> prototipos = new HashMap<>();

    public void guardarPrototipo(String llave, Enemigo prototipo) {
        prototipos.put(llave, prototipo);
    }

    public Enemigo obtenerClon(String llave) {
        return prototipos.get(llave).clonar();
    }
}