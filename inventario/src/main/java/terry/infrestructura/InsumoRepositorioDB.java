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
    private String sqlConsultPorNombre = "SELECT 1 FROM insumo WHERE nombre = ?";
    private String sqlInsert = "INSERT INTO insumo (nombre, categoria, unidadMedida, stockActual, stockMinimo) VALUES (?, ?, ?, ?, ?)";
    private String sqlDelete = "DELETE FROM insumo WHERE nombre = ?";
    private String sqlUpdate = "UPDATE insumo SET categoria = ?, unidadMedida = ?, stockActual = ?, stockMinimo = ? WHERE nombre = ?";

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
        } catch (Exception e) {
            String mensaje = "Error al consultar la base de datos";
            throw new RuntimeException(mensaje, e);
        }

        return lista;
    }

    // Consultar si existe un insumo en la DB
    public boolean existe(String nombre) {
        try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
             PreparedStatement stm = conn.prepareStatement(this.sqlConsultPorNombre)) {

            stm.setString(1, nombre);

            try (ResultSet res = stm.executeQuery()) {
                return res.next();
            }
        } catch (Exception e) {
            String mensaje = "Error al verificar si existe un insumo en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Grabar un insumo en la base de datos
    public boolean grabar(Insumo insumo) {
        // Validar si el nombre del insumo es repetido
        if (this.existe(insumo.getNombre())) {
            throw new RuntimeException("El insumo ya existe en la DB: " + insumo.getNombre());
        }

        // Insertar el nuevo insumo
        try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
             PreparedStatement stm = conn.prepareStatement(this.sqlInsert)) {

            stm.setString(1, insumo.getNombre());
            stm.setString(2, insumo.getCategoria());
            stm.setString(3, insumo.getUnidadMedida());
            stm.setInt(4, (int) insumo.getStockActual());
            stm.setInt(5, (int) insumo.getStockMinimo());

            int filas = stm.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            String mensaje = "Error al grabar un nuevo insumo en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Actualizar un insumo en la base de datos
    public boolean actualizar(Insumo insumo) {
        try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
             PreparedStatement stm = conn.prepareStatement(this.sqlUpdate)) {

            stm.setString(1, insumo.getCategoria());
            stm.setString(2, insumo.getUnidadMedida());
            stm.setInt(3, (int) insumo.getStockActual());
            stm.setInt(4, (int) insumo.getStockMinimo());
            stm.setString(5, insumo.getNombre());

            int filas = stm.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            String mensaje = "Error al actualizar el insumo en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Borrar un insumo de la base de datos
    public boolean borrar(String nombre) {
        try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
             PreparedStatement stm = conn.prepareStatement(this.sqlDelete)) {

            stm.setString(1, nombre);

            int filas = stm.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            String mensaje = "Error al borrar el insumo en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }
}