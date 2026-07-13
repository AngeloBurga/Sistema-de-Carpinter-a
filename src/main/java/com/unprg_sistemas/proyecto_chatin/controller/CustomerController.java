package com.unprg_sistemas.proyecto_chatin.controller;

import com.unprg_sistemas.proyecto_chatin.beans.Customer;
import com.unprg_sistemas.proyecto_chatin.dao.CustomerDAO;
import javax.swing.JOptionPane;

public class CustomerController {
    
    private static final CustomerDAO customerDAO = new CustomerDAO();
    
    public static void registerCustomer(Customer customer){
        try {
            customerDAO.registerCustomer(customer);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    } 
}
