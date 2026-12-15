package terry.aplicacion;

import terry.dominio.InsumoRepositorio;
import terry.infraestructura.InsumoRepositorioHTML;
import terry.infraestructura.InsumoRepositorioJSON;
import terry.infraestructura.InsumoRepositorioTXT;

public class InsumoRepositorioFactory {

    public static InsumoRepositorio get(String tipoArchivo, String nombreArchivo) {
        switch (tipoArchivo.toUpperCase()) {
            case "TXT" -> { return new InsumoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new InsumoRepositorioJSON(nombreArchivo); }
            case "HTML" -> { return new InsumoRepositorioHTML(nombreArchivo); }
            default -> { throw new RuntimeException("Error al crear el repositorio"); }
        }
    }
}