package terry.dominio;

public class Insumo {
    private String nombre;
    private String categoria;
    private String unidadMedida;
    private double stockActual;
    private double stockMinimo;

    public Insumo() {
    }

    public Insumo(String nombre, String categoria, String unidadMedida, double stockActual, double stockMinimo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.unidadMedida = unidadMedida;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    public boolean requiereCompra() {
        return this.stockActual <= this.stockMinimo;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public double getStockActual() {
        return stockActual;
    }

    public void setStockActual(double stockActual) {
        this.stockActual = stockActual;
    }

    public double getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(double stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

	@Override
	public String toString() {
    	return nombre + " [" + categoria + "] - Stock: " + stockActual + " / Mín: " + stockMinimo + " " + 	unidadMedida;
	}
}