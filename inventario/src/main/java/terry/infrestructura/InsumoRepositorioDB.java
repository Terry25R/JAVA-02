package terry.infraestructura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import terry.dominio.Insumo;
import terry.dominio.InsumoRepositorio;

public class InsumoRepositorioDB implements InsumoRepositorio {
    // Atributos
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsult = "SELECT nombre, categoria, unidadMedida, stockActual, stockMinimo FROM insumo";

    // Constructores
    public InsumoRepositorioDB(String DBUrl, String DBUser, String DBPassword) {
        this.DBUrl = DBUrl;
        this.DBUser = DBUser;
        this.DBPassword = DBPassword;
    }

    // Métodos
    @Override
    public List<Insumo> getAll() {
        List<Insumo> lista = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
             Statement stm = conn.createStatement();
             ResultSet res = stm.executeQuery(this.sqlConsult)) {

            while (res.next()) {
                Insumo insumo = new Insumo(
                    res.getString("nombre"),
                    res.getString("categoria"),
                    res.getString("unidadMedida"),
                    res.getDouble("stockActual"),
                    res.getDouble("stockMinimo")
                );
                lista.add(insumo);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar la base de datos: " + e.getMessage());
        }

        return lista;
    }
}