/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import model.Cliente;

/**
 *
 * @author loure
 */
public interface ClienteDao extends Dao<Cliente> {
    public void delete(List<Cliente> lista) throws Exception;
}
