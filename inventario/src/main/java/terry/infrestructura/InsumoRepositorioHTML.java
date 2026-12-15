package terry.infraestructura;

import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InsumoRepositorioHTML implements InsumoRepositorio {
    private final String nombreArchivo;

    public InsumoRepositorioHTML(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Insumo> getAll() {
        List<Insumo> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Paths.get(nombreArchivo), StandardCharsets.UTF_8);
            Pattern patronFila = Pattern.compile("<tr[^>]*>(.*?)</tr>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
            Pattern patronCelda = Pattern.compile("<td[^>]*>(.*?)</td>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);

            Matcher matcherFila = patronFila.matcher(contenido);
            while (matcherFila.find()) {
                String filaHtml = matcherFila.group(1);
                List<String> celdas = new ArrayList<>();

                Matcher matcherCelda = patronCelda.matcher(filaHtml);
                while (matcherCelda.find()) {
                    String valor = matcherCelda.group(1).replaceAll("<[^>]+>", "").trim();
                    celdas.add(valor);
                }

                // Coincide exactamente con los 5 atributos de Insumo
                if (celdas.size() == 5) {
                    Insumo insumo = new Insumo(
                            celdas.get(0),
                            celdas.get(1),
                            celdas.get(2),
                            Double.parseDouble(celdas.get(3)),
                            Double.parseDouble(celdas.get(4))
                    );
                    lista.add(insumo);
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer HTML (" + nombreArchivo + "): " + e.getMessage());
        }
        return lista;
    }
}