package terry.presentacion;

import java.awt.GridLayout;
import javax.swing.*;
import terry.dominio.Insumo;

public class InsumoFormulario {
    // Atributos
    private JPanel panel;
    private JTextField txtNombre;
    private JTextField txtCategoria;
    private JTextField txtUnidadMedida;
    private JTextField txtStockActual;
    private JTextField txtStockMinimo;

    private JButton btnGrabar;
    private JButton btnBorrar;

    // Constructor
    public InsumoFormulario() {
        // Crear el par etiqueta-campo para cada atributo
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblCategoria = new JLabel("Categoría:");
        JLabel lblUnidadMedida = new JLabel("Unidad de medida:");
        JLabel lblStockActual = new JLabel("Stock actual:");
        JLabel lblStockMinimo = new JLabel("Stock mínimo:");

        this.txtNombre = new JTextField(12);
        this.txtCategoria = new JTextField(12);
        this.txtUnidadMedida = new JTextField(12);
        this.txtStockActual = new JTextField(12);
        this.txtStockMinimo = new JTextField(12);

        // Crear los botones del formulario
        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        // Configuración del panel
        this.panel = new JPanel(new GridLayout(6, 2, 5, 5));

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblCategoria);
        panel.add(txtCategoria);

        panel.add(lblUnidadMedida);
        panel.add(txtUnidadMedida);

        panel.add(lblStockActual);
        panel.add(txtStockActual);

        panel.add(lblStockMinimo);
        panel.add(txtStockMinimo);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos getters
    public JPanel getPanel() {
        return panel;
    }

    public JButton getBtnGrabar() {
        return btnGrabar;
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }

    // Método para leer datos del formulario
    public Insumo leerDatos() {
        String nombre = this.txtNombre.getText().trim();
        String categoria = this.txtCategoria.getText().trim();
        String unidadMedida = this.txtUnidadMedida.getText().trim();
        String stockActualTexto = this.txtStockActual.getText().trim();
        String stockMinimoTexto = this.txtStockMinimo.getText().trim();

        if (nombre.isEmpty() || categoria.isEmpty() || unidadMedida.isEmpty()
                || stockActualTexto.isEmpty() || stockMinimoTexto.isEmpty()) {
            throw new RuntimeException("Completa todos los campos antes de grabar.");
        }

        double stockActual;
        double stockMinimo;
        try {
            stockActual = Double.parseDouble(stockActualTexto);
            stockMinimo = Double.parseDouble(stockMinimoTexto);
        } catch (NumberFormatException ex) {
            throw new RuntimeException("Stock actual y stock mínimo deben ser números válidos.", ex);
        }

        Insumo insumo = new Insumo(nombre, categoria, unidadMedida, stockActual, stockMinimo);
        return insumo;
    }

    // Método para cargar datos al formulario
    public void cargarDatos(Insumo insumo) {
        this.txtNombre.setText(insumo.getNombre());
        this.txtCategoria.setText(insumo.getCategoria());
        this.txtUnidadMedida.setText(insumo.getUnidadMedida());
        this.txtStockActual.setText(String.valueOf(insumo.getStockActual()));
        this.txtStockMinimo.setText(String.valueOf(insumo.getStockMinimo()));
    }
}