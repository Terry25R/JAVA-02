package terry.presentacion;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import terry.dominio.Insumo;
import terry.infraestructura.InsumoRepositorioDB;

public class InsumoVentana implements InsumoSalida {
    // Atributo para ejecutar Grabar y Borrar en MySQL
    private InsumoRepositorioDB repo;

    // Constructor vacío (requerido por InsumoSalidaFactory)
    public InsumoVentana() {
    }

    public void setRepositorio(InsumoRepositorioDB repo) {
        this.repo = repo;
    }

    @Override
    public void show(List<Insumo> lista) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Gestión de Insumos");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(900, 500);
            ventana.setLocationRelativeTo(null);
            ventana.setLayout(new BorderLayout());

            // Crear la InsumoTabla con la lista recibida
            InsumoTabla tabla = new InsumoTabla(lista);
            // Crear el formulario
            InsumoFormulario formulario = new InsumoFormulario();

            // Configuración del lienzo de la ventana
            JPanel panelIzquierdo = new JPanel(new BorderLayout());
            panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

            // Agregación de los objetos a la ventana
            ventana.add(panelIzquierdo, BorderLayout.WEST);
            ventana.add(tabla.getPanel(), BorderLayout.CENTER);

            // Configurar el evento click de la tabla de insumos
            tabla.getTabla().getSelectionModel().addListSelectionListener(
                e -> {
                    if (!e.getValueIsAdjusting()) {
                        Insumo insumo = tabla.getInsumoSeleccionado();
                        if (insumo != null) formulario.cargarDatos(insumo);
                    }
                }
            );

            // Configurar el evento click en el botón grabar del formulario
            formulario.getBtnGrabar().addActionListener(
                e -> {
                    if (this.repo == null) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "Para grabar insumos debes configurar tipoEntrada en DB en configuracion.json.",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE
                        );
                        return;
                    }
                    try {
                        Insumo insumo = formulario.leerDatos();
                        this.repo.grabar(insumo);
                        tabla.actualizarDatos(this.repo.getAll());
                        JOptionPane.showMessageDialog(ventana, "Insumo grabado correctamente.");
                    } catch (RuntimeException ex) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            );

            // Configurar el evento click en el botón borrar del formulario
            formulario.getBtnBorrar().addActionListener(
                e -> {
                    if (this.repo == null) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "Para borrar insumos debes configurar tipoEntrada en DB en configuracion.json.",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE
                        );
                        return;
                    }
                    try {
                        Insumo insumo = tabla.getInsumoSeleccionado();
                        if (insumo == null) {
                            JOptionPane.showMessageDialog(ventana, "Selecciona un insumo de la tabla.");
                            return;
                        }
                        boolean borrado = this.repo.borrar(insumo.getNombre());
                        if (borrado) {
                            tabla.actualizarDatos(this.repo.getAll());
                            JOptionPane.showMessageDialog(ventana, "Insumo borrado correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(ventana, "No se encontró el insumo para borrar.");
                        }
                    } catch (RuntimeException ex) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            );

            ventana.setVisible(true);
        });
    }
}