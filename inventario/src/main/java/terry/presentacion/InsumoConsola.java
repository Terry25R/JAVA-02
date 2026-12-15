package terry.presentacion;

import terry.aplicacion.InsumoServicio;
import terry.dominio.Insumo;

import java.util.List;

public class InsumoConsola implements InsumoSalida {

    @Override
    public void show(List<Insumo> lista) {
        imprimirLinea();
        System.out.println(" INVENTARIO PIZZA HUT - REPORTE EN CONSOLA");
        imprimirLinea();

        if (lista == null || lista.isEmpty()) {
            System.out.println(" No se encontraron insumos para mostrar.");
            imprimirLinea();
            return;
        }

        System.out.printf("%-26s | %-10s | %-10s | %-10s | %s%n",
                "INSUMO", "CATEGORÍA", "ACTUAL", "MÍNIMO", "ESTADO");
        imprimirLinea();

        for (Insumo item : lista) {
            String estado = item.requiereCompra() ? "¡COMPRAR!" : "OK";
            System.out.printf("%-26s | %-10s | %6.2f %-3s | %6.2f %-3s | %s%n",
                    item.getNombre(),
                    item.getCategoria(),
                    item.getStockActual(),
                    abreviarUnidad(item.getUnidadMedida()),
                    item.getStockMinimo(),
                    abreviarUnidad(item.getUnidadMedida()),
                    estado);
        }

        imprimirLinea();
        mostrarResumenAlertas(lista);
    }

    private void mostrarResumenAlertas(List<Insumo> lista) {
        InsumoServicio servicio = new InsumoServicio();
        List<Insumo> alertas = servicio.obtenerAlertasCompra(lista);

        System.out.println(" Total insumos: " + lista.size() + " | Alertas de compra: " + alertas.size());
        for (Insumo alerta : alertas) {
            System.out.println("  -> Reabastecer: " + alerta.getNombre()
                    + " (Disponible: " + alerta.getStockActual() + " " + alerta.getUnidadMedida() + ")");
        }
        imprimirLinea();
    }

    private String abreviarUnidad(String unidad) {
        if (unidad == null) return "";
        return switch (unidad.toLowerCase()) {
            case "kilogramos" -> "kg";
            case "litros" -> "L";
            case "unidades" -> "uds";
            default -> unidad;
        };
    }

    private void imprimirLinea() {
        System.out.println("-------------------------------------------------------------------------------");
    }
}