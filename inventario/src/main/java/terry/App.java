package terry;

import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;
import terry.infraestructura.InsumoRepositorioHTML;
import terry.infraestructura.InsumoRepositorioJSON;
import terry.infraestructura.InsumoRepositorioTXT;
import terry.presentacion.InsumoConsola;
import terry.presentacion.InsumoHTML;
import terry.presentacion.InsumoSalida;
import terry.presentacion.InsumoVentana;

import java.util.List;

public class App {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON, TXT o HTML)");
            return;
        }

        String nombreArchivo = args[0];
        String tipoArchivo = args[1].toUpperCase();
        InsumoRepositorio repo;

        if (tipoArchivo.equals("TXT")) {
            repo = new InsumoRepositorioTXT(nombreArchivo);
        } else if (tipoArchivo.equals("JSON")) {
            repo = new InsumoRepositorioJSON(nombreArchivo);
        } else if (tipoArchivo.equals("HTML")) {
            repo = new InsumoRepositorioHTML(nombreArchivo);
        } else {
            System.out.println("Error: Tipo de archivo no soportado (" + tipoArchivo + ")");
            return;
        }

        List<Insumo> lista = repo.getAll();

        // Puedes cambiar entre new InsumoHTML(), new InsumoConsola() o new InsumoVentana()
        InsumoSalida salida = new InsumoHTML();
        salida.show(lista);
    }
}