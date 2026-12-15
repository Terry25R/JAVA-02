package terry.aplicacion;

import terry.dominio.Insumo;
import java.util.ArrayList;
import java.util.List;

public class InsumoServicio {

    public List<Insumo> obtenerAlertasCompra(List<Insumo> inventario) {
        List<Insumo> alertas = new ArrayList<>();
        for (Insumo item : inventario) {
            if (item.requiereCompra()) {
                alertas.add(item);
            }
        }
        return alertas;
    }
}