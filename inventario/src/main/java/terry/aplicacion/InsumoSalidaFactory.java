package terry.aplicacion;

import terry.presentacion.InsumoConsola;
import terry.presentacion.InsumoHTML;
import terry.presentacion.InsumoSalida;
import terry.presentacion.InsumoVentana;

public class InsumoSalidaFactory {
    // Atributos
    private String tipoSalida;

    // Constructor
    public InsumoSalidaFactory(String tipoSalida) {
        this.tipoSalida = tipoSalida;
    }

    // Métodos
    public InsumoSalida get(String tipo) {
        switch (tipo.toUpperCase()) {
            case "CONSOLA" -> { return new InsumoConsola(); }
            case "HTML"    -> { return new InsumoHTML(); }
            case "VENTANA" -> { return new InsumoVentana(); }
            default        -> { throw new RuntimeException("Error al crear la salida: " + tipo); }
        }
    }
}