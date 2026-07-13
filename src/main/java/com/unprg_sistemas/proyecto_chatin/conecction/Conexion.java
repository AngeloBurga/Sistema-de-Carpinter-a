package com.unprg_sistemas.proyecto_chatin.conecction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
    
    Connection conn;
    
    private final String port = "localhost:5432";
    private final String database = "bd_carpentry";
    private final String user = "postgres";
    private final String password = "postgres"; // Corregido: "postgres" con 't'
    
    // Corregido: jdbc en lugar de jdbd y se quitaron los espacios vacíos
    private final String url = "jdbc:postgresql://" + port + "/" + database;
    
    public Connection conexion() throws ClassNotFoundException {
    
        try {
            // Corregido: una sola 's' en postgresql
            Class.forName("org.postgresql.Driver");
            
            conn = DriverManager.getConnection(url, user, password);
            
            System.out.println("Conexión correcta");
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "BD desconectada:00 " + ex.getMessage());            
        }        
        return conn;
    }
}