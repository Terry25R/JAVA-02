package terry.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import terry.dominio.Configuracion;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {

    public static Configuracion get() {
        return get("configuracion.json");
    }

    public static Configuracion get(String rutaArchivo) {
        try {
            String contenido = Files.readString(Path.of(rutaArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            Configuracion config = null;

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
            throw new RuntimeException("Error al leer el archivo de configuración", e);
        }
    }
}