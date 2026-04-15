package ec.edu.utpl.carreras.computacion.proava.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {


    public List<Registration> listar() throws SQLException {
        List<Registration> lista = new ArrayList<>();
        String sql = "SELECT ID, FIRST_NAME, LAST_NAME, AGE FROM REGISTRATION";
        try(Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                lista.add(new Registration(
                        rs.getInt("ID"),
                        rs.getString("FIRST_NAME"),
                        rs.getString("LAST_NAME"),
                        rs.getInt("AGE")
                ));
            }
        }
        return lista;
    }

    public void insertar(Registration registration) throws SQLException {
        String sql = "INSERT INTO REGISTRATION (FIRST_NAME, LAST_NAME, AGE) VALUES (?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, registration.firstName());
            ps.setString(2, registration.lastName());
            ps.setInt(3, registration.age());
            ps.executeUpdate();
        }
    }

    public void actualizar(Registration registration) throws SQLException {
        String sql = "UPDATE REGISTRATION SET FIRST_NAME = ?, LAST_NAME = ?, AGE = ? WHERE ID = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, registration.firstName());
            ps.setString(2, registration.lastName());
            ps.setInt(3, registration.age());
            ps.setInt(4, registration.id());
            ps.executeUpdate();
        }
    }

    public void borrar(int id) throws SQLException {
        String sql = "DELETE FROM REGISTRATION WHERE ID = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
