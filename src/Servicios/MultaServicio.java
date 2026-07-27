package Servicios;

import Proxy_Login.SesionGlobal;
import dao.DAO_Multa;
import modelo.Multa;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import dao.DAO_Usuario;

/**
 * @author fabri
 */
public class MultaServicio {
    private DAO_Multa multaDAO = new DAO_Multa();
    private DAO_Usuario userDao = new DAO_Usuario();
    
    public List<Multa> obtenerMultasActivas(String Rol){
        // 1. Obtenemos la lista que viene del DAO con el LEFT JOIN
        List<Multa> listaCruda = multaDAO.listarDatos();
        
        // 2. Filtramos las multas ficticias con ID 0 antes de procesar roles
        List<Multa> listaCompleta = limpiarRegistrosFantasmas(listaCruda);
        
        switch (Rol) {
            case "Administrador":
                return listaCompleta;
                
            case "Estudiante":
                return multaEstudiante(listaCompleta);
               
            default:
                return new ArrayList<>();
        }
    }
    
    /**
     * Filtra la lista eliminando a los usuarios que vinieron en la query 
     * debido al LEFT JOIN pero que no registran una multa real (id_multa == 0).
     */
    private List<Multa> limpiarRegistrosFantasmas(List<Multa> listaCruda) {
        List<Multa> limpia = new ArrayList<>();
        if (listaCruda != null) {
            for (Multa m : listaCruda) {
                // Si el ID es mayor a 0, es una multa legítima
                if (m.getId_multa() > 0) {
                    limpia.add(m);
                }
            }
        }
        return limpia;
    }
    
    private List<Multa> multaEstudiante(List<Multa> listCompleta){
        List<Multa> listaFiltrada = new ArrayList<>();
        
        String usuarioEntro = SesionGlobal.emailUsuario;
        int user_id = userDao.buscarporCorreo(usuarioEntro);
        
        for (Multa multa : listCompleta) {
            if (multa.getPrestamo().getUsuario().getId_usuario() == user_id) {
                listaFiltrada.add(multa);
            }
        }
        return listaFiltrada;
    }

    /**
     * Procesa el pago de una multa en la base de datos.
     * Retorna true si el pago se registró correctamente.
     */
    public boolean pagarMulta(int idMulta, boolean estadoPagoActual) {
        // Validación de negocio: no se puede pagar algo que ya está pagado
        if (estadoPagoActual) {
            return false; 
        }

        // Crear y configurar el objeto multa con el nuevo estado de pago
        Multa m = new Multa();
        m.setId_multa(idMulta);
        m.setEstado_pago(true);
        m.setDetalle_multa("sin multa");
        m.setFecha_pago(LocalDate.now()); 

        // Guardar cambios a través del DAO
        multaDAO.actualizarDato(m);
        return true;
    }
}