package terry.aplicacion;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import terry.dominio.Configuracion;

public class ConfiguracionFactory {

    public static Configuracion get(String ruta) {
        try {
            String contenido = Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
            JsonElement elemento = JsonParser.parseString(contenido);

            JsonObject fila;
            if (elemento.isJsonArray()) {
                if (elemento.getAsJsonArray().size() == 0) {
                    throw new RuntimeException("El archivo de configuración está vacío: " + ruta);
                }
                fila = elemento.getAsJsonArray().get(0).getAsJsonObject();
            } else {
                fila = elemento.getAsJsonObject();
            }

            String tipoEntrada = fila.get("tipoEntrada").getAsString();
            String nombreArchivo = fila.get("nombreArchivo").getAsString();
            String tipoSalida = fila.get("tipoSalida").getAsString();
            String nombreArchivoHTML = fila.get("nombreArchivoHTML").getAsString();
            String nombrePlantillaHTML = fila.get("nombrePlantillaHTML").getAsString();
            String DBUrl = fila.get("DBUrl").getAsString();
            String DBUser = fila.get("DBUser").getAsString();
            String DBPassword = fila.get("DBPassword").getAsString();

            return new Configuracion(
                tipoEntrada,
                nombreArchivo,
                tipoSalida,
                nombreArchivoHTML,
                nombrePlantillaHTML,
                DBUrl,
                DBUser,
                DBPassword
            );
        } catch (IOException e) {
            throw new RuntimeException("Error al leer el archivo de configuración: " + ruta, e);
        }
    }
}