/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.dao.ClienteDao;
import model.dao.DaoFactory;
import view.JanelaPrincipalView;

/**
 *
 * @author loure
 */
public class Main {
    
    public static void main(String[] args) {
        JanelaPrincipalView view = new JanelaPrincipalView();
        view.setVisible(true);
        
        ClienteDao clienteDao = DaoFactory.getClienteDao();
//        VeiculoDao veiculoDao = DaoFactory.getVeiculoDao();
        
        new ClienteController(view, clienteDao);
//        new VeiculoController(view, veiculoDao);
        
        
        
    }


    
    
    
}
