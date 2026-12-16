package terry.aplicacion;

import terry.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

public class ConfiguracionFactory {
    public static Configuracion get() {
        Configuracion config = new Configuracion();
        try {
            String contenido = Files.readString(Path.of("configuracion.json"));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            for (JsonElement elemento : datos) {
                JsonObject campos = elemento.getAsJsonObject();
                config = new Configuracion(
                    campos.get("tipoArchivo").getAsString(),
                    campos.get("nombreArchivo").getAsString(),
                    campos.get("tipoSalida").getAsString(),
                    campos.get("nombreArchivoHTML").getAsString(),
                    campos.get("nombrePlantillaHTML").getAsString()
                );
            }
            return config;
        } catch (Exception e) {
            String message = "Error al leer el archivo de configuración.";
            throw new RuntimeException(message, e);
        }
    }
}