package com.unprg_sistemas.proyecto_chatin.dao;

import com.unprg_sistemas.proyecto_chatin.beans.Customer;
import com.unprg_sistemas.proyecto_chatin.conecction.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CustomerDAO {

    private final Conexion conex = new Conexion();
    private String sql;

    public boolean registerCustomer(Customer customer) {

        sql = "call sp_registerCustomer(?,?,?,?,?)";

        try (Connection conn = conex.conexion(); CallableStatement cs = conn.prepareCall(sql)) {

            cs.setString(1, customer.getName());
            cs.setString(2, customer.getL_name());
            cs.setString(3, customer.getDni());
            cs.setString(4, customer.getPhone());
            cs.setString(5, customer.getAddress());
            cs.execute();
            cs.close();
            conn.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getNextException());
            return false;
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return false;
        }
        return true;
    }

}
