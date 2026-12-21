package terry.presentacion;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import terry.dominio.Insumo;

public class InsumoVentana implements InsumoSalida {
    // Atributos
    private String titulo;
    private int largo;
    private int alto;

    // Constructores
    public InsumoVentana() {
        this.titulo = "Inventario Pizza Hut";
        this.largo = 800;
        this.alto = 400;
    }

    public InsumoVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void show(List<Insumo> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Insumo> lista) {
        JFrame ventana = new JFrame(titulo);
        // Configurar la geometría de la ventana
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Agregar el formulario arriba a la izquierda y la tabla en el centro
        InsumoFormulario formulario = new InsumoFormulario();
        InsumoTabla tabla = new InsumoTabla(lista);

        JPanel panelIzquierdo = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelIzquierdo.add(formulario.getPanel());

        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);
        ventana.setVisible(true);
    }
}