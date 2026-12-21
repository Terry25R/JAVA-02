package terry.aplicacion;

import terry.dominio.Configuracion;
import terry.dominio.InsumoRepositorio;
import terry.infraestructura.InsumoRepositorioDB;
import terry.infraestructura.InsumoRepositorioHTML;
import terry.infraestructura.InsumoRepositorioJSON;
import terry.infraestructura.InsumoRepositorioTXT;

public class InsumoRepositorioFactory {

    public static InsumoRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada().toUpperCase()) {
            case "TXT" -> {
                return new InsumoRepositorioTXT(config.getNombreArchivo());
            }
            case "JSON" -> {
                return new InsumoRepositorioJSON(config.getNombreArchivo());
            }
            case "HTML" -> {
                return new InsumoRepositorioHTML(config.getNombreArchivo());
            }
            case "DB" -> {
                return new InsumoRepositorioDB(
                    config.getDBUrl(),
                    config.getDBUser(),
                    config.getDBPassword()
                );
            }
            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}