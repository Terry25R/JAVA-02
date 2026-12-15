package terry;

import terry.aplicacion.ConfiguracionFactory;
import terry.aplicacion.InsumoRepositorioFactory;
import terry.dominio.Configuracion;
import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;
import terry.presentacion.InsumoHTML;

import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get();

        InsumoRepositorio repo = InsumoRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo()
        );
        List<Insumo> lista = repo.getAll();

        InsumoHTML html = new InsumoHTML();
        html.show(lista);
    }
}