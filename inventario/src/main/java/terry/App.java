package terry;

import terry.aplicacion.InsumoServicio;
import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;
import terry.infraestructura.InsumoRepositorioHTML;
import terry.infraestructura.InsumoRepositorioJSON;
import terry.infraestructura.InsumoRepositorioTXT;
import terry.presentacion.InsumoVentana;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON, TXT o HTML)");
            return;
        }

        String nombreArchivo = args[0];
        String tipoArchivo = args[1].toUpperCase();
        List<Insumo> lista = new ArrayList<>();

        if (tipoArchivo.equals("TXT")) {
            InsumoRepositorio repo = new InsumoRepositorioTXT(nombreArchivo);
            lista = repo.getAll();
        } else if (tipoArchivo.equals("JSON")) {
            InsumoRepositorio repo = new InsumoRepositorioJSON(nombreArchivo);
            lista = repo.getAll();
        } else if (tipoArchivo.equals("HTML")) {
            InsumoRepositorio repo = new InsumoRepositorioHTML(nombreArchivo);
            lista = repo.getAll();
        } else {
            System.out.println("Tipo no soportado: " + tipoArchivo);
            return;
        }

        // Salida en consola para observar los datos cargados
        System.out.println("\n=== CARGADO DESDE: " + nombreArchivo + " (" + tipoArchivo + ") ===");
        for (Insumo item : lista) {
            System.out.println(" - " + item);
        }

        InsumoServicio servicio = new InsumoServicio();
        List<Insumo> alertas = servicio.obtenerAlertasCompra(lista);
        System.out.println("\nInsumos que requieren compra: " + alertas.size());

        // Despliegue en ventana gráfica
        InsumoVentana ventana = new InsumoVentana();
        ventana.show(lista);
    }
}