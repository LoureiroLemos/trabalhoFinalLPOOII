/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import model.Cliente;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author loure
 */
public class ClienteDaoSql implements ClienteDao {
    
    private ConnectionFactory connectionFactory;
    private final String insert = "insert into cliente(nome, sobrenome, cpf, rg, endereco) values (?, ?, ?, ?, ?)";
    private final String select = "select * from cliente";
    private final String update = "update cliente set nome=?, sobrenome=?, cpf=?, rg=?, endereco=? where id=?";
    private final String delete = "delete from cliente where id=?";
    
    private ClienteDaoSql(){}
    
    private static ClienteDaoSql dao;
    public static ClienteDaoSql getClienteDaoSql(){
        if(dao == null){
            return dao = new ClienteDaoSql();
        } else {
            return dao;
        }
    }
    
    public ClienteDaoSql(ConnectionFactory conFactory){
        this.connectionFactory = conFactory;
    }
    
    @Override
    public void add(Cliente cliente) throws Exception {
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stmtAdiciona = connection.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS);
            )
        {
            stmtAdiciona.setString(1, cliente.getNome());
            stmtAdiciona.setString(2, cliente.getSobrenome());
            stmtAdiciona.setString(3, cliente.getCpf());
            stmtAdiciona.setString(4, cliente.getRg());
            stmtAdiciona.setString(5, cliente.getEndereco());
            
            stmtAdiciona.execute();
            
            ResultSet rs = stmtAdiciona.getGeneratedKeys();
            rs.next();
            long id = rs.getLong(1);
            cliente.setId(id);
        }
    }
    
    @Override
    public List<Cliente> getAll() throws Exception {
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stmtLista = connection.prepareStatement(select);
            ResultSet rs = stmtLista.executeQuery();
            ){
        
            List<Cliente> clientes = new ArrayList();
            while(rs.next()){
                long id = rs.getLong("id");
                String nome = rs.getString("nome");
                String sobrenome = rs.getString("sobrenome");
                String cpf = rs.getString("cpf");
                String rg = rs.getString("rg");
                String endereco = rs.getString("endereco");
                
                
                clientes.add(new Cliente(nome, sobrenome, rg, cpf, endereco));
            }
            
            return clientes;
        }                
    }    

    @Override
    public void update(Cliente cliente) throws Exception {
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stmtAtualiza = connection.prepareStatement(update);
            ){
            stmtAtualiza.setString(1, cliente.getNome());
            stmtAtualiza.setString(2, cliente.getSobrenome());
            stmtAtualiza.setString(3, cliente.getCpf());
            stmtAtualiza.setString(4, cliente.getRg());
            stmtAtualiza.setString(5, cliente.getEndereco());
            stmtAtualiza.executeUpdate();
        }
    }
    
    @Override
    public void delete(List<Cliente> lista) throws Exception {
        for(Cliente cliente: lista){
            delete(cliente);
        }
    }

    @Override
    public void delete(Cliente cliente) throws Exception {
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stmtExcluir = connection.prepareStatement(delete);
            ){
            stmtExcluir.setLong(1, cliente.getId());
            stmtExcluir.executeUpdate();
        }
    }

    @Override
    public Cliente getById(Cliente cliente) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    @Override
    public void deleteAll() throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
