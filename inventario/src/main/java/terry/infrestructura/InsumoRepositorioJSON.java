package terry.infraestructura;

import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InsumoRepositorioJSON implements InsumoRepositorio {
    private final String nombreArchivo;

    public InsumoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Insumo> getAll() {
        List<Insumo> lista = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        String nombre = "";
        String categoria = "";
        String unidadMedida = "";
        double stockActual = 0;
        double stockMinimo = 0;

        try (Scanner lector = new Scanner(archivo, "UTF-8")) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();

                if (linea.contains("\"nombre\"")) {
                    nombre = limpiarTexto(linea);
                } else if (linea.contains("\"categoria\"")) {
                    categoria = limpiarTexto(linea);
                } else if (linea.contains("\"unidadMedida\"")) {
                    unidadMedida = limpiarTexto(linea);
                } else if (linea.contains("\"stockActual\"")) {
                    stockActual = limpiarNumero(linea);
                } else if (linea.contains("\"stockMinimo\"")) {
                    stockMinimo = limpiarNumero(linea);
                } else if (linea.contains("}")) {
                    Insumo nuevo = new Insumo(nombre, categoria, unidadMedida, stockActual, stockMinimo);
                    lista.add(nuevo);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo JSON: " + nombreArchivo);
        }

        return lista;
    }

    private String limpiarTexto(String linea) {
        String[] partes = linea.split(":");
        return partes[1].replace("\"", "").replace(",", "").trim();
    }

    private double limpiarNumero(String linea) {
        String[] partes = linea.split(":");
        String valor = partes[1].replace(",", "").trim();
        return Double.parseDouble(valor);
    }
}