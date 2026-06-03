/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.List;

/**
 *
 * @author fabri
 */
public interface Crud_Generico<T> {
    public void crearDato(T obj);
    public void actualizarDato(T obj);
    public void eliminarDato(int id);
    public List<T> listarDatos();
    public T buscarporID(int id);
    
}
