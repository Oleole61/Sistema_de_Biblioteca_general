/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CONEXIONPG {
    // Crear una instancia estática de la clase Singleton
    //al poner static hace independite del obejeto
    private static CONEXIONPG instancia;
    //guarda la Conexion en la variable conexion
    private Connection conexion;
    //datos para el driverManager
    private final String URL="jdbc:postgresql://localhost:5432/bd_biblioteca_utp_proyect";
    private final String USER="postgres";
    private final String PASSWORD="Tallarinesrojos";
    
    private CONEXIONPG(){
        try{
            conexion = DriverManager.getConnection(URL,USER,PASSWORD);
            System.out.println("Conexion exitosa");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    // Método público para obtener la única instancia de la clase
    //get de insatancia, el get permite solo obetener datos mas no afectarlos
    //si la variable instancia esta vacia se llama al contructor por unica ves
    //si instancia si esta llena entos solo se retorna ese valor
    
    public static synchronized CONEXIONPG getInstancia(){
    if (instancia == null) {
            instancia = new CONEXIONPG();
        }
        return instancia;
    }
    //metodo para obtener conexion
    public Connection getConexion(){
        return conexion;
    }
}
