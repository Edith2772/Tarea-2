/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBHelper {

    private Connection conn;
    
    private static final String URL = "jdbc:mysql://localhost/empresa"; 
    private static final String USER = "root";
    private static final String PASSWORD = "Admin$1234";

    public DBHelper() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD); 
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Class not found", ex);
        } catch (SQLException ex) {
            throw new RuntimeException("SQL Exception", ex); 
        }      
    }
    public void InsertarEmpleado(String nombre, String departamento) {
        String sql = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";
        
        try (PreparedStatement ps = this.conn.prepareStatement(sql)) { 
            ps.setString(1, nombre);
            ps.setString(2, departamento);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("SQL Exception", ex); 
        }
    }

    public ResultSet getEmpleadosResultSet() {
        String sql = "SELECT id, nombre, departamento FROM empleados";
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(sql);
        } catch (SQLException ex) {
            throw new RuntimeException("SQL Exception", ex);
        }
    }

    public void close() throws SQLException {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            throw ex; 
        }
    }
}
