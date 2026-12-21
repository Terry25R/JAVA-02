package terry.dominio;

public class Configuracion {
    // Atributos
    private String tipoEntrada;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    // Constructores
    public Configuracion() {
    }

    public Configuracion(String tipoEntrada, String nombreArchivo, String tipoSalida,
                         String nombreArchivoHTML, String nombrePlantillaHTML,
                         String DBUrl, String DBUser, String DBPassword) {
        this.tipoEntrada = tipoEntrada;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.DBUrl = DBUrl;
        this.DBUser = DBUser;
        this.DBPassword = DBPassword;
    }

    // Métodos
    public String getTipoEntrada() { return tipoEntrada; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getDBUrl() { return DBUrl; }
    public String getDBUser() { return DBUser; }
    public String getDBPassword() { return DBPassword; }
}