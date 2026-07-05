/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy_Login;

/**
 *
 * @author fabri
 */
public class Proxylogin implements IAutenticador{
    private AutenticadorReal auntenticadorreal;
    private String gmail;
    public Proxylogin(String gmail) {
        this.gmail=gmail;
    }
    
    

    @Override
    public String autenticar(String email, String clave) {
        if (email.length() < 3) return null;
    
    if (auntenticadorreal == null) auntenticadorreal = new AutenticadorReal();
    
    String emailValidado = auntenticadorreal.autenticar(email, clave);
    
    // Guardamos el email para usarlo en otras ventanas
    if (emailValidado != null) {
        SesionGlobal.emailUsuario = emailValidado;
    }
    
    return emailValidado;
    }

   
    
    
}
