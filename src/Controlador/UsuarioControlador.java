package Controlador;

import VISTA.Menu_general;
import Servicios.UsuarioServicio;
import modelo.Usuario;
import Util.Validador;

import java.util.List;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class UsuarioControlador {
    private Menu_general vista;
    private UsuarioServicio servicio;

    public UsuarioControlador(Menu_general vista, UsuarioServicio servicio) {
        this.vista = vista;
        this.servicio = servicio;
        
        // Cargar los usuarios en la tabla apenas arranca el sistema
        this.actualizarTablaUsuario();
        
        this.vista.getUregistro_btn().addActionListener(e -> ejecutarBotonRegistro());
        
        if (this.vista.getUeditar_btn() != null) {
            this.vista.getUeditar_btn().addActionListener(e -> ejecutarBotonActualizar());
        }
        
        this.vista.getUeliminar_btn().addActionListener(e -> ejecutarBotonEliminar());
    }

    private void ejecutarBotonEliminar() {
        JTable tabla = this.vista.getUsuarios_tbl();
        DefaultTableModel modeloUsuario = (DefaultTableModel) tabla.getModel();
        int filaSeleccionada = tabla.getSelectedRow();
    
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Seleccione un elemento de la tabla por favor.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
    
        int id = (int) modeloUsuario.getValueAt(filaSeleccionada, 0);
        String nombre = (String) modeloUsuario.getValueAt(filaSeleccionada, 2);
        String apellido = (String) modeloUsuario.getValueAt(filaSeleccionada, 3);
    
        int confirmar = JOptionPane.showConfirmDialog(
                this.vista, 
                "¿Está seguro de que desea eliminar al usuario: " + nombre + " " + apellido + "?", 
                "Confirmar Eliminación", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
    
        if (confirmar == JOptionPane.YES_OPTION) {
            try {
                servicio.eliminarUsuario(id);
                this.actualizarTablaUsuario();
                JOptionPane.showMessageDialog(this.vista, "Usuario eliminado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.vista, "Error al eliminar: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void ejecutarBotonActualizar() {
        JTable tabla = this.vista.getUsuarios_tbl();
        DefaultTableModel modeloUsuario = (DefaultTableModel) tabla.getModel();
        int filaSeleccionada = tabla.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this.vista, "Seleccione un elemento de la tabla por favor.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // 1. Extraer datos de la fila seleccionada
        int idOld = (int) modeloUsuario.getValueAt(filaSeleccionada, 0);
        int rolOld = (int) modeloUsuario.getValueAt(filaSeleccionada, 1);
        String nombreOld = (String) modeloUsuario.getValueAt(filaSeleccionada, 2);
        String apellidoOld = (String) modeloUsuario.getValueAt(filaSeleccionada, 3);
        String edadOld = String.valueOf(modeloUsuario.getValueAt(filaSeleccionada, 4));
        String telefonoOld = (String) modeloUsuario.getValueAt(filaSeleccionada, 5);
        String emailOld = (String) modeloUsuario.getValueAt(filaSeleccionada, 6);
        String contraOld = (String) modeloUsuario.getValueAt(filaSeleccionada, 7);
        
        // 2. Crear campos de texto precargados
        JTextField txtNombre = new JTextField(nombreOld);
        JTextField txtApellido = new JTextField(apellidoOld);
        JTextField txtEdad = new JTextField(edadOld);
        JTextField txtTelefono = new JTextField(telefonoOld);
        JTextField txtEmail = new JTextField(emailOld);
        JTextField txtContra = new JTextField(contraOld);
        
        JPanel panelL = new JPanel(new GridLayout(6, 2, 5, 5));
        panelL.add(new JLabel("Nombre:"));
        panelL.add(txtNombre);
        panelL.add(new JLabel("Apellido:"));
        panelL.add(txtApellido);
        panelL.add(new JLabel("Edad:"));
        panelL.add(txtEdad);
        panelL.add(new JLabel("Teléfono:"));
        panelL.add(txtTelefono);
        panelL.add(new JLabel("Email:"));
        panelL.add(txtEmail);
        panelL.add(new JLabel("Contraseña:"));
        panelL.add(txtContra);
        
        // 3. Mostrar diálogo
        int resultado = JOptionPane.showConfirmDialog(
                this.vista,
                panelL,
                "Editar campos del usuario",
                JOptionPane.OK_CANCEL_OPTION
        );
         
        // 4. Procesar la respuesta con validaciones
        if (resultado == JOptionPane.OK_OPTION) {
            String email = txtEmail.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String nombreInput = txtNombre.getText().trim();
            String apellidoInput = txtApellido.getText().trim();

            if (!Validador.validarEmail(email)) {
                JOptionPane.showMessageDialog(this.vista, "El correo ingresado no tiene un formato válido.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!Validador.validarTelefono(telefono)) {
                JOptionPane.showMessageDialog(this.vista, "El teléfono debe contener exactamente 9 dígitos numéricos.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String nombreFormateado = Validador.capitalizarTexto(nombreInput);
            String apellidoFormateado = Validador.capitalizarTexto(apellidoInput);

            try {
                this.procesarActualizacion(
                        idOld,
                        nombreFormateado,
                        apellidoFormateado,
                        txtEdad.getText().trim(),
                        telefono,
                        email,
                        txtContra.getText().trim(),
                        rolOld
                );
                
                this.actualizarTablaUsuario();
                JOptionPane.showMessageDialog(this.vista, "Usuario actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public void procesarActualizacion(int id, String nombre, String apellido, String txtEdad, 
                                      String telefono, String email, String contra, int idRol) throws Exception {
        int edad;
        try {
            edad = Integer.parseInt(txtEdad.trim());
        } catch (NumberFormatException e) {
            throw new Exception("La edad debe ser un número entero válido.");
        }
        
        servicio.actualizarUsuario(id, nombre, apellido, edad, telefono, email, contra, idRol);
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
        panel.add(new JLabel("Teléfono: ")); 
        panel.add(txtTelefono);
        panel.add(new JLabel("Email: ")); 
        panel.add(txtEmail);
        panel.add(new JLabel("Contraseña: ")); 
        panel.add(txtContraseña);
        panel.add(new JLabel("Rol (0-3): ")); 
        panel.add(txtRol);
        
        int resultado = JOptionPane.showConfirmDialog(this.vista, panel, "Ingresar Datos del Usuario", JOptionPane.OK_CANCEL_OPTION);
        
        if(resultado == JOptionPane.OK_OPTION){
            if(txtNombre.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty() ||
               txtEdad.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty() ||
               txtContraseña.getText().trim().isEmpty() || txtRol.getText().trim().isEmpty()){
                
                JOptionPane.showMessageDialog(this.vista, "Todos los campos obligatorios deben ser completados.", "Campos Incompletos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String email = txtEmail.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String nombreInput = txtNombre.getText().trim();
            String apellidoInput = txtApellido.getText().trim();

            if (!Validador.validarEmail(email)) {
                JOptionPane.showMessageDialog(this.vista, "El correo ingresado no tiene un formato válido.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!Validador.validarTelefono(telefono)) {
                JOptionPane.showMessageDialog(this.vista, "El teléfono debe contener exactamente 9 dígitos numéricos.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String nombreFormateado = Validador.capitalizarTexto(nombreInput);
            String apellidoFormateado = Validador.capitalizarTexto(apellidoInput);
            
            try {
                int edad = Integer.parseInt(txtEdad.getText().trim());
                int rol = Integer.parseInt(txtRol.getText().trim());
                
                Usuario nuevoUsuario = servicio.registrarBaseUsuario(
                        nombreFormateado, 
                        apellidoFormateado,
                        edad, 
                        telefono, 
                        email, 
                        txtContraseña.getText().trim(), 
                        rol
                );
                
                // Si el rol ingresado corresponde a Estudiante (código 3)
                if(rol == 3){
                    ejecutarRegistroAnidadoEstudiante(nuevoUsuario);
                }
                
                this.actualizarTablaUsuario();
                JOptionPane.showMessageDialog(this.vista, "Usuario registrado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista, "La Edad y el Rol deben ser valores numéricos enteros.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "Validación del Sistema", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    private void ejecutarRegistroAnidadoEstudiante(Usuario user) throws Exception {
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
        
        int resultado1 = JOptionPane.showConfirmDialog(this.vista, panel1, "Datos Adicionales: Estudiante", JOptionPane.OK_CANCEL_OPTION);
        
        if(resultado1 == JOptionPane.OK_OPTION){
            if(txtcodigo.getText().trim().isEmpty() || txtCarrera.getText().trim().isEmpty() || txtCiclo.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this.vista, "Registro de Estudiante incompleto. Solo se guardaron los datos básicos del usuario.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                int ciclo = Integer.parseInt(txtCiclo.getText().trim());
                servicio.registrarEstudiante(txtcodigo.getText().trim(), txtCarrera.getText().trim(), ciclo, user);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this.vista, "El ciclo debe ser un número entero. No se pudo completar el perfil de estudiante.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this.vista, ex.getMessage(), "Error en Registro Estudiante", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this.vista, "No se completó la información adicional del estudiante.", "Registro Parcial", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void actualizarTablaUsuario(){
        DefaultTableModel modeloUsuario = new DefaultTableModel();
        modeloUsuario.addColumn("id");
        modeloUsuario.addColumn("Rol");
        modeloUsuario.addColumn("Nombre");
        modeloUsuario.addColumn("Apellido");
        modeloUsuario.addColumn("Edad");
        modeloUsuario.addColumn("Teléfono");
        modeloUsuario.addColumn("Email");
        modeloUsuario.addColumn("Clave");
        modeloUsuario.addColumn("Estado");
        
        List<Usuario> usuariosActivos = servicio.obtenerUsuariosActivos();
        
        for (Usuario usuario : usuariosActivos) {
            modeloUsuario.addRow(new Object[]{
                usuario.getId_usuario(),
                usuario.getRol() != null ? usuario.getRol().getId_rol() : 0,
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