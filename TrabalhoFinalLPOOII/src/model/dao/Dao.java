/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;

/**
 *
 * @author loure
 * @param <T>
 */
public interface Dao<T> {
    public void add(T object) throws Exception;
    public List<T> getAll() throws Exception;
    public T getById(T object) throws Exception;
    public void update(T object) throws Exception;
    public void delete(T object) throws Exception;
    public void deleteAll() throws Exception;
    
}
