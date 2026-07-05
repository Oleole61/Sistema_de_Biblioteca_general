/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Proxy_Login;

import modelo.Usuario;

/**
 *
 * @author fabri
 */
public interface IAutenticador {
    public String autenticar(String email, String clave);
}
