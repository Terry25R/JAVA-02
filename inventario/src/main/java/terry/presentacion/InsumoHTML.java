package terry.presentacion;

import terry.dominio.Insumo;
import java.awt.Desktop;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InsumoHTML implements InsumoSalida {

    @Override
    public void show(List<Insumo> lista) {
        String tabla = "<table border=\"1\">";
        tabla += "<tr><th>Nombre</th><th>Categoría</th><th>Unidad</th><th>Stock Actual</th><th>Stock Mínimo</th></tr>";

        for (Insumo insumo : lista) {
            String nombre = insumo.getNombre();
            String categoria = insumo.getCategoria();
            String unidad = insumo.getUnidadMedida();
            double stockActual = insumo.getStockActual();
            double stockMinimo = insumo.getStockMinimo();

            String fila = "<tr>";
            fila += "<td>" + nombre + "</td>";
            fila += "<td>" + categoria + "</td>";
            fila += "<td>" + unidad + "</td>";
            fila += "<td>" + stockActual + "</td>";
            fila += "<td>" + stockMinimo + "</td>";
            fila += "</tr>";
            tabla += fila;
        }
        tabla += "</table>";

        String html = "<!DOCTYPE html>"
                + "<html lang=\"es\">"
                + "<head><meta charset=\"UTF-8\"><title>Inventario Pizza Hut</title></head>"
                + "<body>"
                + "<h1>Inventario de Insumos - Pizza Hut</h1>"
                + tabla
                + "</body>"
                + "</html>";

        try {
            Files.writeString(Path.of("salida.html"), html);
            File archivo = new File("salida.html");
            Desktop.getDesktop().browse(archivo.toURI());
        } catch (Exception e) {
            String mensaje = "Error al generar o abrir el archivo de salida HTML";
            throw new RuntimeException(mensaje, e);
        }
    }
}