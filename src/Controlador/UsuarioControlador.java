/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import VISTA.Menu_general;
import Servicios.UsuarioServicio;
import modelo.Usuario;
import java.util.List;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author fabri
 */
public class UsuarioControlador {
    private Menu_general vista;
    private UsuarioServicio servicio;

    public UsuarioControlador(Menu_general vista, UsuarioServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
        
        this.vista.getUregistro_btn().addActionListener(e -> ejecutarBotonRegistro());
    }
    
    private void ejecutarBotonRegistro(){
        JTextField txtRol = new JTextField(5);
        JTextField txtNombre = new JTextField(15);
        JTextField txtApellido = new JTextField(15);
        JTextField txtEdad = new JTextField(5);
        JTextField txtTelefono = new JTextField(15);
        JTextField txtContraseña = new JTextField(15);
        JTextField txtEmail = new JTextField(15);
        
        JPanel panel = new JPanel(new GridLayout(7,2,5,5));
        panel.add(new JLabel("Nombre: ")); 
        panel.add(txtNombre);
        
        panel.add(new JLabel("Apellido: ")); 
        panel.add(txtApellido);
        
        panel.add(new JLabel("Edad: ")); 
        panel.add(txtEdad);
        
        panel.add(new JLabel("Telefono: ")); 
        panel.add(txtTelefono);
        
        panel.add(new JLabel("Email: ")); 
        panel.add(txtEmail);
        
        panel.add(new JLabel("Contraseña: ")); 
        panel.add(txtContraseña);
        
        panel.add(new JLabel("Rol (0-3): ")); 
        panel.add(txtRol);
        
        int resultado = JOptionPane.showConfirmDialog(this.vista, panel,"Ingresar Datos del Usuario", JOptionPane.OK_CANCEL_OPTION);
        
        if(resultado==JOptionPane.OK_OPTION){
            if(txtNombre.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty() ||
               txtEdad.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty() ||
                txtContraseña.getText().trim().isEmpty() || txtRol.getText().trim().isEmpty()){
                
                JOptionPane.showMessageDialog(this.vista, "Todos los campos del usuario son obligatorios","Campos Incompletos",JOptionPane.WARNING_MESSAGE);
                return;
                
            }
            
            try {
                int edad = Integer.parseInt(txtEdad.getText().trim());
                int rol = Integer.parseInt(txtRol.getText().trim());
                
                Usuario nuevoUsuario = servicio.registrarBaseUsuario(txtNombre.getText().trim(), txtApellido.getText().trim(),
                        edad, txtTelefono.getText().trim(), txtEmail.getText().trim(), txtContraseña.getText().trim(),rol);
                
                if(rol==3){
                    ejecutarRegistroAnidadoEstudiante(nuevoUsuario);
                }
                
                this.actualizarTablaUsuario();
                JOptionPane.showMessageDialog(this.vista, "Usuario registrado exitosamente","Exito",JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista, "La Edad y el Rol deben recibir valores númericos enteros", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(),"Validadcion del Sistema", JOptionPane.WARNING_MESSAGE);
            }
        }
        
    }
    
    private void ejecutarRegistroAnidadoEstudiante(Usuario user){
        JTextField txtcodigo = new JTextField(15);
        JTextField txtCarrera = new JTextField(15);
        JTextField txtCiclo = new JTextField(5);
        
        JPanel panel1 = new JPanel(new GridLayout(3,2,5,5));
        panel1.add(new JLabel("Código: "));
        panel1.add(txtcodigo);
        
        panel1.add(new JLabel("Carrera: "));
        panel1.add(txtCarrera);
        
        panel1.add(new JLabel("Ciclo: "));
        panel1.add(txtCiclo);
        
        int resultado1 = JOptionPane.showConfirmDialog(this.vista, panel1,"Datos Adicionales: Estudiante", JOptionPane.OK_CANCEL_OPTION);
        
        if(resultado1 == JOptionPane.OK_OPTION){
            if(txtcodigo.getText().trim().isEmpty() || txtCarrera.getText().trim().isEmpty() || txtCiclo.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this.vista, "Registro de Estudiante incompleto. Se guardaron los datos batos. ", "Advertencia",JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                
            int ciclo= Integer.parseInt(txtCiclo.getText().trim());
            servicio.registrarEstudiante(txtcodigo.getText().trim(),txtCarrera.getText().trim() , ciclo, user);
            
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista,"El ciclo debe ser un número entero. No se pudo completar el perfil de estudiante.","Error de Formato",JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                 JOptionPane.showMessageDialog(this.vista,ex.getMessage(),"Error de Formato",JOptionPane.ERROR_MESSAGE);
            }
            
        }
        
        
    }
    
    public void actualizarTablaUsuario(){
        DefaultTableModel modeloUsuario = new DefaultTableModel();
        modeloUsuario.addColumn("id");
        modeloUsuario.addColumn("Rol");
        modeloUsuario.addColumn("Nombre");
        modeloUsuario.addColumn("Apellido");
        modeloUsuario.addColumn("Edad");
        modeloUsuario.addColumn("Telefono");
        modeloUsuario.addColumn("Email");
        modeloUsuario.addColumn("Clave");
        modeloUsuario.addColumn("Estado");
        
        List<Usuario> usuariosActivos = servicio.obtenerUsuariosActivos();
        
        for (Usuario usuario : usuariosActivos) {
            modeloUsuario.addRow(new Object[]{
                usuario.getId_usuario(),
                usuario.getRol().getId_rol(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEdad(),
                usuario.getTelefono(),
                usuario.getEmail(),
                usuario.getClave(),
                usuario.getActivoString()
            });
        }
        this.vista.getUsuarios_tbl().setModel(modeloUsuario);
    }
}
