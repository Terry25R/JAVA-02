package terry.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import terry.dominio.Insumo;

public class InsumoTabla {
    // Atributos
    private List<Insumo> lista;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JScrollPane panel;

    // Constructor
    public InsumoTabla(List<Insumo> lista) {
        String[] columnas = {"Nombre", "Categoría", "Unidad de Medida", "Stock Actual", "Stock Mínimo"};
        this.modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.actualizarDatos(lista);
        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    public Insumo getInsumoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return null;
        int indice = tabla.convertRowIndexToModel(fila);
        if (indice < 0 || indice >= lista.size()) return null;

        return lista.get(indice);
    }

    public void actualizarDatos(List<Insumo> nuevaLista) {
        this.lista = nuevaLista;
        modelo.setRowCount(0);
        for (Insumo insumo : nuevaLista) {
            Object[] fila = {
                insumo.getNombre(),
                insumo.getCategoria(),
                insumo.getUnidadMedida(),
                insumo.getStockActual(),
                insumo.getStockMinimo()
            };
            modelo.addRow(fila);
        }
    }
}