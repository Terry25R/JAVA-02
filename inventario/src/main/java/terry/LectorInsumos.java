package terry;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LectorInsumos {

    public static List<Insumo> cargarDesdeJson(String rutaArchivo) {
        List<Insumo> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        // Variables temporales para ir guardando los datos de cada insumo
        String nombre = "";
        String categoria = "";
        String unidadMedida = "";
        double stockActual = 0;
        double stockMinimo = 0;

        try (Scanner lector = new Scanner(archivo, "UTF-8")) {
            
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim(); // .trim() quita los espacios de los lados

                if (linea.contains("\"nombre\"")) {
                    nombre = limpiarTexto(linea);
                } 
                else if (linea.contains("\"categoria\"")) {
                    categoria = limpiarTexto(linea);
                } 
                else if (linea.contains("\"unidadMedida\"")) {
                    unidadMedida = limpiarTexto(linea);
                } 
                else if (linea.contains("\"stockActual\"")) {
                    stockActual = limpiarNumero(linea);
                } 
                else if (linea.contains("\"stockMinimo\"")) {
                    stockMinimo = limpiarNumero(linea);
                } 
                else if (linea.contains("}")) {

                    Insumo nuevo = new Insumo(nombre, categoria, unidadMedida, stockActual, stockMinimo);
                    lista.add(nuevo);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo: " + rutaArchivo);
        }

        return lista;
    }

    // Método auxiliar para extraer el valor de un texto, ej: "nombre": "Leche", -> Leche
    private static String limpiarTexto(String linea) {
        String[] partes = linea.split(":"); 
        String valor = partes[1];           
        return valor.replace("\"", "")      
                    .replace(",", "")       
                    .trim();                
    }

    // Método auxiliar para extraer el valor de un número, ej: "stockActual": 15.5, -> 15.5
    private static double limpiarNumero(String linea) {
        String[] partes = linea.split(":");
        String valor = partes[1].replace(",", "").trim();
        return Double.parseDouble(valor);   // Convierte el texto "15.5" a número decimal
    }

    public static void main(String[] args) {
        List<Insumo> inventario = cargarDesdeJson("src/main/java/terry/insumos.json");

        for (Insumo item : inventario) {
            System.out.println(item);
            if (item.requiereCompra()) {
                System.out.println("  -> ¡ALERTA! Comprar más " + item.getNombre());
            }
        }
    }
}