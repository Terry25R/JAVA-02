package terry;

import terry.aplicacion.ConfiguracionFactory;
import terry.aplicacion.InsumoRepositorioFactory;
import terry.aplicacion.InsumoSalidaFactory;
import terry.dominio.Configuracion;
import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;
import terry.presentacion.InsumoSalida;

import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get();

        InsumoRepositorio repo = InsumoRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo()
        );
        List<Insumo> lista = repo.getAll();

        InsumoSalidaFactory salidaFactory = new InsumoSalidaFactory(config.getTipoSalida());
        InsumoSalida salida = salidaFactory.get(config.getTipoSalida());
        salida.show(lista);
    }
}