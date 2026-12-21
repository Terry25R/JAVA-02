package terry.presentacion;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class InsumoFormulario {
    // Atributos
    private JPanel panel;

    // Constructor
    public InsumoFormulario() {
        // Creación de etiquetas y campos
        JLabel lblNombre = new JLabel("Insumo:");
        JTextField txtNombre = new JTextField(12);

        JLabel lblCategoria = new JLabel("Categoría:");
        JTextField txtCategoria = new JTextField(12);

        JLabel lblStockActual = new JLabel("Stock Actual:");
        JTextField txtStockActual = new JTextField(12);

        // Creación de botones
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Creación del panel manteniendo el GridLayout de clase
        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Colocar cada componente dentro de su propio FlowLayout
        this.panel.add(envolver(lblNombre, FlowLayout.LEFT));
        this.panel.add(envolver(txtNombre, FlowLayout.LEFT));

        this.panel.add(envolver(lblCategoria, FlowLayout.LEFT));
        this.panel.add(envolver(txtCategoria, FlowLayout.LEFT));

        this.panel.add(envolver(lblStockActual, FlowLayout.LEFT));
        this.panel.add(envolver(txtStockActual, FlowLayout.LEFT));

        this.panel.add(envolver(btnGrabar, FlowLayout.CENTER));
        this.panel.add(envolver(btnBorrar, FlowLayout.CENTER));
    }

    // Métodos
    private JPanel envolver(JComponent componente, int alineacion) {
        JPanel contenedor = new JPanel(new FlowLayout(alineacion, 0, 0));
        contenedor.add(componente);
        return contenedor;
    }

    public JPanel getPanel() {
        return panel;
    }
}
