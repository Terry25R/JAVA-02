package terry.presentacion;

import terry.dominio.Insumo;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class InsumoTabla {
    // Atributos
    private JScrollPane panel;

    // Constructores
    public InsumoTabla(List<Insumo> lista) {
        // Configurar el modelo de datos de la tabla
        String[] columnas = {"Insumo", "Categoría", "Stock Actual"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Insumo insumo : lista) {
            Object[] fila = {
                insumo.getNombre(),
                insumo.getCategoria(),
                insumo.getStockActual()
            };
            modelo.addRow(fila);
        }
        // Construir la tabla
        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() { return panel; }
}