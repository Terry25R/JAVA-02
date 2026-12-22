package terry;

import java.util.List;
import terry.aplicacion.ConfiguracionFactory;
import terry.aplicacion.InsumoRepositorioFactory;
import terry.aplicacion.InsumoSalidaFactory;
import terry.dominio.Configuracion;
import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;
import terry.infraestructura.InsumoRepositorioDB;
import terry.presentacion.InsumoSalida;
import terry.presentacion.InsumoVentana;

public class App {
    public static void main(String[] args) {
        // 1. Leer configuracion.json desde la raíz del proyecto
        Configuracion config = ConfiguracionFactory.get("configuracion.json");

        // 2. Pedir el repositorio según tipoEntrada (TXT, JSON, HTML o DB)
        InsumoRepositorio repositorio = InsumoRepositorioFactory.get(config);

        // 3. Traer la lista de insumos
        List<Insumo> lista = repositorio.getAll();

        // 4. Pedir la salida (CONSOLA, HTML o VENTANA) según tipoSalida
        InsumoSalida salida = InsumoSalidaFactory.get(config.getTipoSalida());

        // 5. Conectar el repositorio DB a la ventana para habilitar Grabar y Borrar
        if (salida instanceof InsumoVentana && repositorio instanceof InsumoRepositorioDB) {
            ((InsumoVentana) salida).setRepositorio((InsumoRepositorioDB) repositorio);
        }

        // 6. Mostrar los insumos
        salida.show(lista);
    }
}