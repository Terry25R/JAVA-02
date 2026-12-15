package terry.infraestructura;

import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class InsumoRepositorioTXT implements InsumoRepositorio {
    private final String nombreArchivo;

    public InsumoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Insumo> getAll() {
        List<Insumo> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(nombreArchivo), StandardCharsets.UTF_8);
            for (String linea : lineas) {
                if (linea == null || linea.trim().isEmpty()) {
                    continue;
                }
                String[] campos = linea.split(";");
                Insumo insumo = new Insumo(
                        campos[0].trim(),
                        campos[1].trim(),
                        campos[2].trim(),
                        Double.parseDouble(campos[3].trim()),
                        Double.parseDouble(campos[4].trim())
                );
                lista.add(insumo);
            }
        } catch (Exception e) {
            System.out.println("Error al leer TXT (" + nombreArchivo + "): " + e.getMessage());
        }
        return lista;
    }
}