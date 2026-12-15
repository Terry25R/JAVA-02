package terry.presentacion;

import terry.dominio.Insumo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InsumoVentana implements InsumoSalida {
    private final JFrame frame;

    public InsumoVentana() {
        frame = new JFrame("Inventario Pizza Hut");
        frame.setSize(780, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    @Override
    public void show(List<Insumo> lista) {
        String[] columnas = {"Nombre", "Categoría", "Unidad", "Stock Actual", "Stock Mínimo", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Insumo item : lista) {
            String estado = item.requiereCompra() ? "¡COMPRAR!" : "OK";
            Object[] fila = {
                    item.getNombre(),
                    item.getCategoria(),
                    item.getUnidadMedida(),
                    item.getStockActual(),
                    item.getStockMinimo(),
                    estado
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        frame.add(new JScrollPane(tabla), BorderLayout.CENTER);
        frame.setVisible(true);
    }
}