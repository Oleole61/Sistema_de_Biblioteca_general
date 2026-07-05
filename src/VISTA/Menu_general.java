/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package VISTA;

import dao.DAO_Autor;
import dao.DAO_Categoria;
import dao.DAO_DetallePrestamo;
import dao.DAO_Estudiante;
import dao.DAO_Libro;
import dao.DAO_LibroAutor;
import dao.DAO_Multa;
import dao.DAO_Prestamo;
import dao.DAO_Rol;
import dao.DAO_Usuario;
import java.net.ResponseCache;
import java.util.LinkedList;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Autor;
import modelo.Categoria;
import modelo.Estudiante;
import modelo.Libro;
import modelo.LibroAutor;
import modelo.Rol;
import modelo.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import modelo.DetallePrestamo;
import modelo.Multa;
import modelo.Prestamo;
import Proxy_Login.Proxylogin;
import Proxy_Login.SesionGlobal;


/**
 *
 * @author fabri
 */
public class Menu_general extends javax.swing.JFrame {
    /*Variable gobal para verificar tipo de usuario*/
    Usuario usuariosTipo;
    
    
    /*Para la tabla de Usuarios*/
    DAO_Usuario Usuariod= new DAO_Usuario();
    DAO_Rol Rold= new DAO_Rol();
    DAO_Estudiante Estudianted = new DAO_Estudiante();
    List<Usuario>Usuariosbd = new LinkedList<>();
    List<Rol>Rolbd= new LinkedList<>();
    
    /*Para la tabla de Libros*/
    DAO_Libro Librod= new DAO_Libro();
    DAO_Autor Autord= new DAO_Autor();
    DAO_Categoria Categoriad= new DAO_Categoria();
    DAO_LibroAutor LibroAutord = new DAO_LibroAutor();
    List<LibroAutor>LibroAutorbd=new LinkedList<>();
    
    /*Datos para los prestamos y tabla prestamos*/
    DAO_Prestamo Prestamod= new DAO_Prestamo();
    DAO_DetallePrestamo DetallePrestamod = new DAO_DetallePrestamo();
    List<DetallePrestamo> DetallePrestamobd = new LinkedList<>();
    
    /*Datos para las multas, tablas multas y tabla historial*/
    DAO_Multa Multad = new DAO_Multa();
    List<Multa>Multabd = new LinkedList<>();
    
    
    
    
    /**/
    /**
     * Creates new form Menu_general
     */
    public Menu_general() {
        initComponents();
        
        String usuarioQueEntro = SesionGlobal.emailUsuario;
        Usuario U = Usuariod.buscarporID(Usuariod.buscarporCorreo(usuarioQueEntro));
        nombreUser_lbl.setText(U.getNombre());
        udadUser_lbl.setText(String.valueOf(U.getEdad()));
        cargoUser_lbl.setText(U.getRol().getTipo_rol());
        usuariosTipo=U;
        System.out.println(usuariosTipo.getRol().getTipo_rol());
        
        Rolbd= Rold.listarDatos();
        
        /*Tablas de Usuarios*/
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
        Usuariosbd = Usuariod.listarDatos();
        for (Usuario usuario : Usuariosbd) {
            if(usuario.isActivo()){
            modeloUsuario.addRow(new Object[]{
            usuario.getId_usuario(),
            usuario.getRol().getId_rol(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEdad() ,
            usuario.getTelefono(),
            usuario.getEmail(),
            usuario.getClave(),
            usuario.getActivoString()
            });  
            }
            
        }
        Usuarios_tbl.setModel(modeloUsuario);
        
        /*Tablas de Libros*/
        DefaultTableModel modeloLibro = new DefaultTableModel();
        modeloLibro.addColumn("id");
        modeloLibro.addColumn("ISBN");
        modeloLibro.addColumn("Titulo");
        modeloLibro.addColumn("Categoria");
        modeloLibro.addColumn("Autor");
        modeloLibro.addColumn("Pais");
        modeloLibro.addColumn("Cantidad");
        modeloLibro.addColumn("Estado");
        
        LibroAutorbd = LibroAutord.listarDatos();
        for (LibroAutor LA : LibroAutorbd) {
            
            if(LA.getLibro().isActivo()){
                modeloLibro.addRow(new Object[]{
                LA.getLibro().getId_libros(),
                LA.getLibro().getISBN(),
                LA.getLibro().getTitulo(),
                LA.getLibro().getCategoria().getNombre_categoria(),
                LA.getAutor().getNombre()+" "+LA.getAutor().getApellido(),
                LA.getAutor().getPais(),
                LA.getLibro().getCantidad_disponible(),
                LA.getLibro().getActivoString(),
            });
                
            }
            
        }
        Libros_tbl.setModel(modeloLibro);
        
        DefaultTableModel modeloPrestamos = new DefaultTableModel();
        modeloPrestamos.addColumn("Usuario");
        modeloPrestamos.addColumn("Titutlo");
        modeloPrestamos.addColumn("Categoria");
        modeloPrestamos.addColumn("id_prestamo");
        modeloPrestamos.addColumn("Fecha limite");
        modeloPrestamos.addColumn("Prestamo");
        
        DetallePrestamobd=DetallePrestamod.listarDatos();
        for (DetallePrestamo DP : DetallePrestamobd) {
            if(DP.getPrestamo().isActivo()){
                modeloPrestamos.addRow(new Object[]{
                DP.getPrestamo().getUsuario().getNombre(),
                DP.getLibro().getTitulo(),
                DP.getLibro().getCategoria().getNombre_categoria(),
                DP.getPrestamo().getId_prestamos(),
                DP.getPrestamo().getFecha_limite(),
                DP.getPrestamo().getActivo()
                });
            }
        }
        
        tbl_Prestamos.setModel(modeloPrestamos);
        
        /*Tabla Historial*/
        DefaultTableModel modeloHistorial=new DefaultTableModel();
            modeloHistorial.addColumn("Nombre");
            modeloHistorial.addColumn("Edad");
            modeloHistorial.addColumn("Correo");
            modeloHistorial.addColumn("id_prestamo");
            modeloHistorial.addColumn("Estado");
            Multabd=Multad.listarDatos();
        
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
            
            for (Multa M : Multabd) {
                modeloHistorial.addRow(new Object[]{
                M.getPrestamo().getUsuario().getNombre(),
                M.getPrestamo().getUsuario().getEdad(),
                M.getPrestamo().getUsuario().getEmail(),
                M.getPrestamo().getId_prestamos(),
                M.getPrestamo().getActivo()
                });
            
            }
            
        }else if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Bibliotecario")){
            
            for (Multa M : Multabd) {
                if(M.getPrestamo().isActivo()){
                    modeloHistorial.addRow(new Object[]{
                    M.getPrestamo().getUsuario().getNombre(),
                    M.getPrestamo().getUsuario().getEdad(),
                    M.getPrestamo().getUsuario().getEmail(),
                    M.getPrestamo().getId_prestamos(),
                    M.getPrestamo().getActivo()
                    }); 
                }
            }
        }else{
            for (Multa M : Multabd) {
                if(M.getPrestamo().getUsuario().getId_usuario()==usuariosTipo.getId_usuario()){
                    modeloHistorial.addRow(new Object[]{
                    M.getPrestamo().getUsuario().getNombre(),
                    M.getPrestamo().getUsuario().getEdad(),
                    M.getPrestamo().getUsuario().getEmail(),
                    M.getPrestamo().getId_prestamos(),
                    M.getPrestamo().getActivo()
                    }); 
                }
            }
        }
        
        Historial_tbl.setModel(modeloHistorial);
        
        /*Tabla Multa*/
        DefaultTableModel modeloMulta=new DefaultTableModel();
        modeloMulta.addColumn("Nombre");
        modeloMulta.addColumn("Correo");
        modeloMulta.addColumn("id_multa");
        modeloMulta.addColumn("detalle");
        modeloMulta.addColumn("Pago");
        modeloMulta.addColumn("Fecha pago");
        Multabd=Multad.listarDatos();
        
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
            
            for (Multa M : Multabd) {
                
                if (M.getId_multa() != 0) { // O M.getId_multa() != null, según tu clase
            modeloMulta.addRow(new Object[]{
                M.getPrestamo().getUsuario().getNombre(),
                M.getPrestamo().getUsuario().getEmail(),
                M.getId_multa(),
                M.getDetalle_multa(),
                M.getEstado_pago(),
                M.getFecha_pago()
            });
        }
            }
            
        }else if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Estudiante")){
            
            for (Multa M : Multabd) {
                if(M.getPrestamo().getUsuario().getId_usuario()==usuariosTipo.getId_usuario()){
                modeloMulta.addRow(new Object[]{
                M.getPrestamo().getUsuario().getNombre(),
                M.getPrestamo().getUsuario().getEmail(),
                M.getId_multa(),
                M.getDetalle_multa(),
                M.getEstado_pago(),
                M.getFecha_pago()
                });
                }
            }   
        }
        
        tbl_multas.setModel(modeloMulta);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        yo_pnl = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jPanel23 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jPanel30 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        jPanel32 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        reportes_pnl = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cerrar_pnl = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jPanel22 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        historial_pnl = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jPanel26 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        prestamos_pnl = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jPanel34 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jPanel35 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        jPanel36 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jPanel37 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        jPanel38 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jPanel39 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jPanel40 = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        libros_pnl = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jPanel42 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jPanel43 = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        jPanel44 = new javax.swing.JPanel();
        jLabel42 = new javax.swing.JLabel();
        jPanel45 = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jPanel46 = new javax.swing.JPanel();
        jLabel44 = new javax.swing.JLabel();
        jPanel47 = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        jPanel48 = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        usarios_pnl = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jPanel50 = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        jPanel51 = new javax.swing.JPanel();
        jLabel49 = new javax.swing.JLabel();
        jPanel52 = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jPanel53 = new javax.swing.JPanel();
        jLabel51 = new javax.swing.JLabel();
        jPanel54 = new javax.swing.JPanel();
        jLabel52 = new javax.swing.JLabel();
        jPanel55 = new javax.swing.JPanel();
        jLabel53 = new javax.swing.JLabel();
        jPanel56 = new javax.swing.JPanel();
        jLabel54 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cerrar_pnl1 = new javax.swing.JPanel();
        jLabel70 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelCambiante_ptbl = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        cargoUser_lbl = new javax.swing.JLabel();
        nombreUser_lbl = new javax.swing.JLabel();
        udadUser_lbl = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Usuarios_tbl = new javax.swing.JTable();
        Uregistro_btn = new javax.swing.JButton();
        Ueliminar_btn = new javax.swing.JButton();
        Ueditar_btn = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel58 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Libros_tbl = new javax.swing.JTable();
        Lregistro_btn = new javax.swing.JButton();
        Leliminar_btn = new javax.swing.JButton();
        Leditar_btn = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jLabel65 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        btn_buscar = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel59 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        PLisbn_txt = new javax.swing.JTextField();
        PLtitulo_txt = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        PUcodigo_txt = new javax.swing.JTextField();
        PUnombre_txt = new javax.swing.JTextField();
        PUedad_txt = new javax.swing.JTextField();
        Psolicitar_btn = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbl_Prestamos = new javax.swing.JTable();
        Pdevolver = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel66 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        Hedad_txt = new javax.swing.JTextField();
        Hnombre_txt = new javax.swing.JTextField();
        Hcorreo_txt = new javax.swing.JTextField();
        HFiltrar_btn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        Historial_tbl = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jLabel61 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel62 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tbl_multas = new javax.swing.JTable();
        btn_pagarMulta = new javax.swing.JButton();
        jPanel14 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 0, 0));
        jPanel2.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 0, 0));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario_img_pequeño.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 140, 170));

        yo_pnl.setBackground(new java.awt.Color(153, 0, 0));
        yo_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        yo_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                yo_pnlMouseClicked(evt);
            }
        });
        yo_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Yo");
        yo_pnl.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel18.setBackground(new java.awt.Color(153, 0, 0));
        jPanel18.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel18.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Yo");
        jPanel18.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        yo_pnl.add(jPanel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel23.setBackground(new java.awt.Color(153, 0, 0));
        jPanel23.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel23.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Yo");
        jPanel23.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel24.setBackground(new java.awt.Color(153, 0, 0));
        jPanel24.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel24.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Yo");
        jPanel24.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel23.add(jPanel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        yo_pnl.add(jPanel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        jPanel29.setBackground(new java.awt.Color(153, 0, 0));
        jPanel29.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel29.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel27.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Yo");
        jPanel29.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel30.setBackground(new java.awt.Color(153, 0, 0));
        jPanel30.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel30.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel28.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Yo");
        jPanel30.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel29.add(jPanel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel31.setBackground(new java.awt.Color(153, 0, 0));
        jPanel31.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel31.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel29.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Yo");
        jPanel31.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel32.setBackground(new java.awt.Color(153, 0, 0));
        jPanel32.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel32.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel30.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Yo");
        jPanel32.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel31.add(jPanel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel29.add(jPanel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        yo_pnl.add(jPanel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 210, 50));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Yo");
        yo_pnl.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 30, 50));

        jPanel2.add(yo_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 210, 50));

        reportes_pnl.setBackground(new java.awt.Color(153, 0, 0));
        reportes_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        reportes_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportes_pnlMouseClicked(evt);
            }
        });
        reportes_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel17.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Yo");
        reportes_pnl.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel20.setBackground(new java.awt.Color(153, 0, 0));
        jPanel20.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel20.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel18.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Yo");
        jPanel20.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        reportes_pnl.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 204));
        jLabel7.setText("Reportes");
        reportes_pnl.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, 50));

        jPanel2.add(reportes_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 210, 50));

        cerrar_pnl.setBackground(new java.awt.Color(153, 0, 0));
        cerrar_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cerrar_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cerrar_pnlMouseClicked(evt);
            }
        });
        cerrar_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel19.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Yo");
        cerrar_pnl.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel22.setBackground(new java.awt.Color(153, 0, 0));
        jPanel22.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel22.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Yo");
        jPanel22.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        cerrar_pnl.add(jPanel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(204, 204, 204));
        jLabel8.setText("Multas");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        cerrar_pnl.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, -1, 50));

        jPanel2.add(cerrar_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        historial_pnl.setBackground(new java.awt.Color(153, 0, 0));
        historial_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        historial_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                historial_pnlMouseClicked(evt);
            }
        });
        historial_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Yo");
        historial_pnl.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel26.setBackground(new java.awt.Color(153, 0, 0));
        jPanel26.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel26.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Yo");
        jPanel26.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        historial_pnl.add(jPanel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel27.setBackground(new java.awt.Color(153, 0, 0));
        jPanel27.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel27.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel25.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Yo");
        jPanel27.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel28.setBackground(new java.awt.Color(153, 0, 0));
        jPanel28.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel28.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel26.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Yo");
        jPanel28.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel27.add(jPanel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        historial_pnl.add(jPanel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(204, 204, 204));
        jLabel6.setText("Historial");
        historial_pnl.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, 50));

        jPanel2.add(historial_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 210, 50));

        prestamos_pnl.setBackground(new java.awt.Color(153, 0, 0));
        prestamos_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        prestamos_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                prestamos_pnlMouseClicked(evt);
            }
        });
        prestamos_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel31.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("Yo");
        prestamos_pnl.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel34.setBackground(new java.awt.Color(153, 0, 0));
        jPanel34.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel34.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel32.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("Yo");
        jPanel34.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        prestamos_pnl.add(jPanel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel35.setBackground(new java.awt.Color(153, 0, 0));
        jPanel35.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel35.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel33.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("Yo");
        jPanel35.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel36.setBackground(new java.awt.Color(153, 0, 0));
        jPanel36.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel36.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel34.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("Yo");
        jPanel36.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel35.add(jPanel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        prestamos_pnl.add(jPanel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        jPanel37.setBackground(new java.awt.Color(153, 0, 0));
        jPanel37.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel37.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel35.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("Yo");
        jPanel37.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel38.setBackground(new java.awt.Color(153, 0, 0));
        jPanel38.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel38.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel36.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("Yo");
        jPanel38.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel37.add(jPanel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel39.setBackground(new java.awt.Color(153, 0, 0));
        jPanel39.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel39.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel37.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("Yo");
        jPanel39.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel40.setBackground(new java.awt.Color(153, 0, 0));
        jPanel40.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel40.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel38.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setText("Yo");
        jPanel40.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel39.add(jPanel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel37.add(jPanel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        prestamos_pnl.add(jPanel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 210, 50));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setText("Prestamos");
        prestamos_pnl.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 50));

        jPanel2.add(prestamos_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 210, 50));

        libros_pnl.setBackground(new java.awt.Color(153, 0, 0));
        libros_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        libros_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                libros_pnlMouseClicked(evt);
            }
        });
        libros_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel39.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("Yo");
        libros_pnl.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel42.setBackground(new java.awt.Color(153, 0, 0));
        jPanel42.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel42.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel40.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("Yo");
        jPanel42.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        libros_pnl.add(jPanel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel43.setBackground(new java.awt.Color(153, 0, 0));
        jPanel43.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel43.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel41.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("Yo");
        jPanel43.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel44.setBackground(new java.awt.Color(153, 0, 0));
        jPanel44.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel44.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel42.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("Yo");
        jPanel44.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel43.add(jPanel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        libros_pnl.add(jPanel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        jPanel45.setBackground(new java.awt.Color(153, 0, 0));
        jPanel45.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel45.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel43.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("Yo");
        jPanel45.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel46.setBackground(new java.awt.Color(153, 0, 0));
        jPanel46.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel46.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel44.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("Yo");
        jPanel46.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel45.add(jPanel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel47.setBackground(new java.awt.Color(153, 0, 0));
        jPanel47.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel47.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel45.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setText("Yo");
        jPanel47.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel48.setBackground(new java.awt.Color(153, 0, 0));
        jPanel48.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel48.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel46.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(255, 255, 255));
        jLabel46.setText("Yo");
        jPanel48.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel47.add(jPanel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel45.add(jPanel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        libros_pnl.add(jPanel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 210, 50));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Libros");
        libros_pnl.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, -1, 50));

        jPanel2.add(libros_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 210, 50));

        usarios_pnl.setBackground(new java.awt.Color(153, 0, 0));
        usarios_pnl.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        usarios_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                usarios_pnlMouseClicked(evt);
            }
        });
        usarios_pnl.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel47.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setText("Yo");
        usarios_pnl.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel50.setBackground(new java.awt.Color(153, 0, 0));
        jPanel50.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel50.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel48.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setText("Yo");
        jPanel50.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        usarios_pnl.add(jPanel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel51.setBackground(new java.awt.Color(153, 0, 0));
        jPanel51.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel51.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel49.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(255, 255, 255));
        jLabel49.setText("Yo");
        jPanel51.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel52.setBackground(new java.awt.Color(153, 0, 0));
        jPanel52.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel52.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel50.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(255, 255, 255));
        jLabel50.setText("Yo");
        jPanel52.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel51.add(jPanel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        usarios_pnl.add(jPanel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        jPanel53.setBackground(new java.awt.Color(153, 0, 0));
        jPanel53.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel53.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel51.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(255, 255, 255));
        jLabel51.setText("Yo");
        jPanel53.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel54.setBackground(new java.awt.Color(153, 0, 0));
        jPanel54.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel54.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel52.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(255, 255, 255));
        jLabel52.setText("Yo");
        jPanel54.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel53.add(jPanel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel55.setBackground(new java.awt.Color(153, 0, 0));
        jPanel55.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel55.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel53.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(255, 255, 255));
        jLabel53.setText("Yo");
        jPanel55.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel56.setBackground(new java.awt.Color(153, 0, 0));
        jPanel56.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel56.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel54.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(255, 255, 255));
        jLabel54.setText("Yo");
        jPanel56.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel55.add(jPanel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jPanel53.add(jPanel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 210, 50));

        usarios_pnl.add(jPanel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 210, 50));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("Usuarios");
        usarios_pnl.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, 50));

        jPanel2.add(usarios_pnl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 220, 210, 50));

        cerrar_pnl1.setBackground(new java.awt.Color(153, 0, 0));
        cerrar_pnl1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cerrar_pnl1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cerrar_pnl1MouseClicked(evt);
            }
        });
        cerrar_pnl1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel70.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(255, 255, 255));
        jLabel70.setText("Yo");
        cerrar_pnl1.add(jLabel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        jPanel25.setBackground(new java.awt.Color(153, 0, 0));
        jPanel25.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel25.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel71.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(255, 255, 255));
        jLabel71.setText("Yo");
        jPanel25.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, -1, -1));

        cerrar_pnl1.add(jPanel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 210, 50));

        jLabel72.setBackground(new java.awt.Color(255, 255, 255));
        jLabel72.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel72.setForeground(new java.awt.Color(204, 204, 204));
        jLabel72.setText("Cerrar");
        cerrar_pnl1.add(jLabel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, -1, 50));

        jPanel2.add(cerrar_pnl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 210, 590));
        jPanel1.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        panelCambiante_ptbl.setBackground(new java.awt.Color(153, 153, 153));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario_img_mediano.png"))); // NOI18N
        jPanel3.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 250, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        jLabel12.setBackground(new java.awt.Color(255, 255, 255));
        jLabel12.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Cargo:");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 280, -1, 50));

        jLabel13.setBackground(new java.awt.Color(255, 255, 255));
        jLabel13.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Nombre:");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, 50));

        jLabel14.setBackground(new java.awt.Color(255, 255, 255));
        jLabel14.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Edad:");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 190, -1, 50));

        cargoUser_lbl.setText("\"Cargo del usuario\"");
        jPanel3.add(cargoUser_lbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, 120, 30));

        nombreUser_lbl.setText("\"Nombre del usuario\"");
        jPanel3.add(nombreUser_lbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 160, 120, 30));

        udadUser_lbl.setText("\"Edad del usuario\"");
        jPanel3.add(udadUser_lbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 240, 120, 30));

        panelCambiante_ptbl.addTab("tab1", jPanel3);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel57.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel4.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        Usuarios_tbl.setBackground(new java.awt.Color(255, 255, 255));
        Usuarios_tbl.setForeground(new java.awt.Color(102, 102, 102));
        Usuarios_tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Usuarios_tbl.setGridColor(new java.awt.Color(102, 102, 102));
        Usuarios_tbl.setSelectionForeground(new java.awt.Color(102, 102, 102));
        jScrollPane1.setViewportView(Usuarios_tbl);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 890, 350));

        Uregistro_btn.setText("Registro");
        Uregistro_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Uregistro_btnActionPerformed(evt);
            }
        });
        jPanel4.add(Uregistro_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 460, 120, 60));

        Ueliminar_btn.setText("Eliminar");
        Ueliminar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Ueliminar_btnActionPerformed(evt);
            }
        });
        jPanel4.add(Ueliminar_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 460, 120, 60));

        Ueditar_btn.setText("Editar");
        Ueditar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Ueditar_btnActionPerformed(evt);
            }
        });
        jPanel4.add(Ueditar_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 460, 120, 60));

        panelCambiante_ptbl.addTab("tab2", jPanel4);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel58.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel5.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        Libros_tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(Libros_tbl);

        jPanel5.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 890, 320));

        Lregistro_btn.setText("Registro");
        Lregistro_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Lregistro_btnActionPerformed(evt);
            }
        });
        Lregistro_btn.addVetoableChangeListener(new java.beans.VetoableChangeListener() {
            public void vetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {
                Lregistro_btnVetoableChange(evt);
            }
        });
        jPanel5.add(Lregistro_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 450, 130, 60));

        Leliminar_btn.setText("Eliminar");
        Leliminar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Leliminar_btnActionPerformed(evt);
            }
        });
        jPanel5.add(Leliminar_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 450, 130, 60));

        Leditar_btn.setText("Editar");
        Leditar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Leditar_btnActionPerformed(evt);
            }
        });
        jPanel5.add(Leditar_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 450, 130, 60));

        jPanel13.setBackground(new java.awt.Color(204, 204, 204));
        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel65.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(0, 0, 0));
        jLabel65.setText("Busqueda");
        jPanel13.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, -1));

        jLabel69.setForeground(new java.awt.Color(0, 0, 0));
        jLabel69.setText("Tituto:");
        jPanel13.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));
        jPanel13.add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, 200, 30));

        btn_buscar.setText("Buscar");
        btn_buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_buscarActionPerformed(evt);
            }
        });
        jPanel13.add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 90, 110, 30));

        jPanel5.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 410, 290, 140));

        panelCambiante_ptbl.addTab("tab3", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel59.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel6.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        jPanel10.setBackground(new java.awt.Color(204, 204, 204));
        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Libro", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 0, 12), new java.awt.Color(0, 0, 0))); // NOI18N
        jPanel10.setForeground(new java.awt.Color(255, 255, 255));

        jLabel63.setForeground(new java.awt.Color(0, 0, 0));
        jLabel63.setText("ISBN:");

        jLabel64.setForeground(new java.awt.Color(0, 0, 0));
        jLabel64.setText("Titulo:");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel63)
                    .addComponent(jLabel64))
                .addGap(15, 15, 15)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PLisbn_txt, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                    .addComponent(PLtitulo_txt))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel63)
                    .addComponent(PLisbn_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel64)
                    .addComponent(PLtitulo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(62, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 20, 240, 150));

        jPanel11.setBackground(new java.awt.Color(204, 204, 204));
        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 0, 12), new java.awt.Color(0, 0, 0))); // NOI18N
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Nombre:");
        jPanel11.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel55.setForeground(new java.awt.Color(0, 0, 0));
        jLabel55.setText("Codigo:");
        jPanel11.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        jLabel56.setForeground(new java.awt.Color(0, 0, 0));
        jLabel56.setText("Edad:");
        jPanel11.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        PUcodigo_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PUcodigo_txtActionPerformed(evt);
            }
        });
        jPanel11.add(PUcodigo_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 30, 130, -1));
        jPanel11.add(PUnombre_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 60, 130, -1));
        jPanel11.add(PUedad_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 90, 130, -1));

        jPanel6.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 240, 150));

        Psolicitar_btn.setText("Solicitar");
        Psolicitar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Psolicitar_btnActionPerformed(evt);
            }
        });
        jPanel6.add(Psolicitar_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 60, 140, 50));

        tbl_Prestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(tbl_Prestamos);

        jPanel6.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 870, 250));

        Pdevolver.setText("Devolver");
        Pdevolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PdevolverActionPerformed(evt);
            }
        });
        jPanel6.add(Pdevolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 470, 140, 50));

        panelCambiante_ptbl.addTab("tab4", jPanel6);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel60.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel7.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        jLabel66.setText("Nombre:");

        jLabel67.setText("Correo");

        jLabel68.setText("edad:");

        Hedad_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Hedad_txtActionPerformed(evt);
            }
        });

        Hnombre_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Hnombre_txtActionPerformed(evt);
            }
        });

        Hcorreo_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Hcorreo_txtActionPerformed(evt);
            }
        });

        HFiltrar_btn.setText("Buscar");
        HFiltrar_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HFiltrar_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel67)
                    .addComponent(jLabel66))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Hnombre_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Hcorreo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(jLabel68)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Hedad_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(HFiltrar_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel66)
                    .addComponent(jLabel68)
                    .addComponent(Hnombre_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Hedad_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel67)
                    .addComponent(Hcorreo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(HFiltrar_btn, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel7.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 440, 120));

        Historial_tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(Historial_tbl);

        jPanel7.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 750, 380));

        panelCambiante_ptbl.addTab("tab5", jPanel7);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel61.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel8.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        panelCambiante_ptbl.addTab("tab6", jPanel8);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Logo_utp_pequeño.png"))); // NOI18N
        jPanel9.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 50));

        tbl_multas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane5.setViewportView(tbl_multas);

        jPanel9.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 880, 270));

        btn_pagarMulta.setText("Pagar");
        btn_pagarMulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_pagarMultaActionPerformed(evt);
            }
        });
        jPanel9.add(btn_pagarMulta, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 390, 170, 70));

        panelCambiante_ptbl.addTab("tab7", jPanel9);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 948, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );

        panelCambiante_ptbl.addTab("tab8", jPanel14);

        jPanel1.add(panelCambiante_ptbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 950, 590));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1161, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void yo_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_yo_pnlMouseClicked
        panelCambiante_ptbl.setSelectedIndex(0);
    }//GEN-LAST:event_yo_pnlMouseClicked

    private void usarios_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usarios_pnlMouseClicked
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
           panelCambiante_ptbl.setSelectedIndex(1); 
        }else{
            JOptionPane.showMessageDialog(null, "Solo para administradores", "Aviso",3);
        }
        
    }//GEN-LAST:event_usarios_pnlMouseClicked

    private void libros_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_libros_pnlMouseClicked
        panelCambiante_ptbl.setSelectedIndex(2);
    }//GEN-LAST:event_libros_pnlMouseClicked

    private void prestamos_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prestamos_pnlMouseClicked
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Bibliotecario")){
           panelCambiante_ptbl.setSelectedIndex(3);
        }else{
            JOptionPane.showMessageDialog(null, "Solo para bibliotecarios", "Aviso",3);
        }
        
        
    }//GEN-LAST:event_prestamos_pnlMouseClicked

    private void historial_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_historial_pnlMouseClicked
        panelCambiante_ptbl.setSelectedIndex(4);
    }//GEN-LAST:event_historial_pnlMouseClicked

    private void reportes_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportes_pnlMouseClicked
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
           panelCambiante_ptbl.setSelectedIndex(5);
        }else{
            JOptionPane.showMessageDialog(null, "Solo para administradores", "Aviso",3);
        }
        
    }//GEN-LAST:event_reportes_pnlMouseClicked

    private void cerrar_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cerrar_pnlMouseClicked
        panelCambiante_ptbl.setSelectedIndex(6);
        
        
    }//GEN-LAST:event_cerrar_pnlMouseClicked

    private void Uregistro_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Uregistro_btnActionPerformed
        DefaultTableModel modeloUsuario = (DefaultTableModel) Usuarios_tbl.getModel();
        JTextField txtRol = new JTextField(5);
        JTextField txtNombre = new JTextField(15);
        JTextField txtApellido = new JTextField(15);
        JTextField txtEdad = new JTextField(5);
        JTextField txtTelefono = new JTextField(15);
        JTextField txtcontraseña = new JTextField(15);
        JTextField txtEmail = new JTextField(15);
        JTextField txtcodigo = new JTextField(15);
        JTextField txtCarrera = new JTextField(15);
        JTextField txtCiclo = new JTextField(5);
        

        JPanel panel = new JPanel(new java.awt.GridLayout(7,2));
        
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        
        panel.add(new JLabel("Apellido:"));
        panel.add(txtApellido);
        
        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);
        
        panel.add(new JLabel("Telefono:"));
        panel.add(txtTelefono);
        
        panel.add(new JLabel("Email:"));
        panel.add(txtEmail);
        
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtcontraseña);
        
        panel.add(new JLabel("Rol:"));
        panel.add(txtRol);
        
        int resultado = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Ingresar Datos",
                JOptionPane.OK_CANCEL_OPTION
        );
         
          if (resultado == JOptionPane.OK_OPTION) {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                int edad = Integer.parseInt(txtEdad.getText());
                String telefono = txtTelefono.getText();
                String email = txtEmail.getText();
                String contra=txtcontraseña.getText();
                boolean estado = true;
            
                int rol = Integer.parseInt(txtRol.getText());
                
                /*validaciones*/
                boolean esNombreValido = !nombre.isEmpty();
                boolean esApellidoValido = !apellido.isEmpty();
                boolean esEdadValida = edad >= 13;
                boolean esTelefonoValido = !telefono.isEmpty();
                boolean esEmailValido = !email.isEmpty();
                boolean esContraValida = !contra.isEmpty();
                boolean esRolValido = (rol >= 0 && rol <= 3);
                
               if(esNombreValido && esApellidoValido && esEdadValida && esTelefonoValido && 
                    esEmailValido && esContraValida && esRolValido){
                    Rol roltemp = encontrarrol(rol);
                    Usuario user= new Usuario(nombre, apellido, edad, telefono, email, contra,estado, roltemp);
                    Usuariod.crearDato(user);
              
                    if(rol == 3){
                        JPanel panel1 = new JPanel(new java.awt.GridLayout(3,2));
                 
                        panel1.add(new JLabel("Codigo"));
                        panel1.add(txtcodigo);
                 
                        panel1.add(new JLabel("Carrera"));
                        panel1.add(txtCarrera);
                 
                        panel1.add(new JLabel("Ciclo"));
                        panel1.add(txtCiclo);
                 
                 
                        int resultado1 = JOptionPane.showConfirmDialog(
                            null,
                            panel1,
                            "Ingresar Datos",
                            JOptionPane.OK_CANCEL_OPTION
                        );
                
                        if(resultado1 == JOptionPane.OK_OPTION){
                            String Codigo = txtcodigo.getText();
                            String Carrera = txtCarrera.getText();
                            int Ciclo = Integer.parseInt(txtCiclo.getText());
                       
                            int id_newuser=Usuariod.buscarporNombre(nombre, apellido);
                            Estudiante estudent= new Estudiante(Codigo, Carrera, Ciclo, id_newuser, nombre, apellido, edad, telefono, email, roltemp);
                            Estudianted.crearDato(estudent);
                        }   
                    }
                }else{
                     JOptionPane.showMessageDialog(null,
                    "Hubo un error pon los datos correctos","ERROR",2); 
                }
            }    
            
        reloadTable(modeloUsuario);     
    }//GEN-LAST:event_Uregistro_btnActionPerformed
    
    private void reloadTable( DefaultTableModel modelo){
        Usuariosbd=Usuariod.listarDatos();
        modelo.setRowCount(0);
        for (Usuario usuario : Usuariosbd) {
            if(usuario.isActivo()){
            modelo.addRow(new Object[]{
            usuario.getId_usuario(),
            usuario.getRol().getId_rol(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEdad() ,
            usuario.getTelefono(),
            usuario.getEmail(),
            usuario.getClave(),
            usuario.getActivoString()
            });  
            }
            
        }
    }
    
    private void reloadTableL( DefaultTableModel modelo){
        LibroAutorbd=LibroAutord.listarDatos();
        modelo.setRowCount(0);
        for (LibroAutor LA : LibroAutorbd) {
            if(LA.getLibro().isActivo()){
                modelo.addRow(new Object[]{
                LA.getLibro().getId_libros(),
                LA.getLibro().getISBN(),
                LA.getLibro().getTitulo(),
                LA.getLibro().getCategoria().getNombre_categoria(),
                LA.getAutor().getNombre()+" "+LA.getAutor().getApellido(),
                LA.getAutor().getPais(),
                LA.getLibro().getCantidad_disponible(),
                LA.getLibro().getActivoString(),
                });
            }
        }
    }
    
    private void reloadTableDP( DefaultTableModel modelo){
        DetallePrestamobd=DetallePrestamod.listarDatos();
        modelo.setRowCount(0);
        
        for (DetallePrestamo DP : DetallePrestamobd) {
            if(DP.getPrestamo().isActivo()){
                modelo.addRow(new Object[]{
                DP.getPrestamo().getUsuario().getNombre(),
                DP.getLibro().getTitulo(),
                DP.getLibro().getCategoria().getNombre_categoria(),
                DP.getPrestamo().getId_prestamos(),
                DP.getPrestamo().getFecha_limite(),
                DP.getPrestamo().getActivo()
                });
            }
        } 
    }
    
    private void reloadTableM( DefaultTableModel modelo){
        Multabd=Multad.listarDatos();
        modelo.setRowCount(0);
          if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
            
            for (Multa M : Multabd) {
                
                if (M.getId_multa() != 0) { // O M.getId_multa() != null, según tu clase
            modelo.addRow(new Object[]{
                M.getPrestamo().getUsuario().getNombre(),
                M.getPrestamo().getUsuario().getEmail(),
                M.getId_multa(),
                M.getDetalle_multa(),
                M.getEstado_pago(),
                M.getFecha_pago()
            });
        }
            }
            
        }else if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Estudiante")){
            
            for (Multa M : Multabd) {
                if(M.getPrestamo().getUsuario().getId_usuario()==usuariosTipo.getId_usuario()){
                modelo.addRow(new Object[]{
                M.getPrestamo().getUsuario().getNombre(),
                M.getPrestamo().getUsuario().getEmail(),
                M.getId_multa(),
                M.getDetalle_multa(),
                M.getEstado_pago(),
                M.getFecha_pago()
                });
                }
            }   
        }
    }
    
    
    
    private Rol encontrarrol(int rolnum){
         for (Rol r : Rolbd) {
            switch (rolnum) {
                case 1:
                    Rol Roltemp1 = new Rol(rolnum, r.getTipo_rol());
                    return Roltemp1;
                case 2:
                    Rol Roltemp2 = new Rol(rolnum, r.getTipo_rol());
                    return Roltemp2;
                case 3:
                    Rol Roltemp3 = new Rol(rolnum, r.getTipo_rol());
                    return Roltemp3;
                default:
                    throw new AssertionError();
            }
        }
       return null;
    }
    
    private void Lregistro_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Lregistro_btnActionPerformed
        
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
        DefaultTableModel modeloLibro = (DefaultTableModel) Libros_tbl.getModel();
        
        JTextField txtTitulo = new JTextField(15);
        JTextField txtISBN = new JTextField(5);
        List<Categoria>Cat= new LinkedList<>();
        Cat=Categoriad.listarDatos();
        JComboBox<Categoria>cbCategoria= new JComboBox<>();
        for (Categoria categoria : Cat) {
            cbCategoria.addItem(categoria);
        }
        
        JTextField txtNombreA = new JTextField(15);
        JTextField txtApellidoA = new JTextField(15);
        JTextField txtPaisA = new JTextField(15);
        JTextField txtcantidad = new JTextField(15);
        
        
        

        JPanel panel = new JPanel(new java.awt.GridLayout(9,2));
        
        
        panel.add(new JLabel("Datos del Libro: "));
        panel.add(new JLabel(" "));
        
        panel.add(new JLabel("Titulo: "));
        panel.add(txtTitulo);
        
        panel.add(new JLabel("ISBN:"));
        panel.add(txtISBN);
        
        panel.add(new JLabel("Categoria:"));
        panel.add(cbCategoria);
        
        
        panel.add(new JLabel("Datos del Autor: "));
        panel.add(new JLabel(" "));
        
        panel.add(new JLabel("Nombre :"));
        panel.add(txtNombreA);
        
        panel.add(new JLabel("Apellido:"));
        panel.add(txtApellidoA);
        
        panel.add(new JLabel("Pais:"));
        panel.add(txtPaisA);
        
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtcantidad);
        
         int resultado = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Ingresar Datos",
                JOptionPane.OK_CANCEL_OPTION
        );
         
          if (resultado == JOptionPane.OK_OPTION) {
            String Titulo = txtTitulo.getText();
            String ISBN = txtISBN.getText();
            Categoria Categoria = (Categoria) cbCategoria.getSelectedItem();
            String Nombre = txtNombreA.getText();
            String Apellido = txtApellidoA.getText();
            String pais = txtPaisA.getText();
            
            int cantidad = Integer.parseInt(txtcantidad.getText());
            
            if(!(Titulo.isEmpty() && ISBN.isEmpty() && Categoria.getNombre_categoria().isEmpty() && Nombre.isEmpty() && Apellido.isEmpty() && pais.isEmpty() && cantidad<0)){
               Categoria c = new Categoria(Categoria.getId_categoria(), Categoria.getNombre_categoria(),true);
            
                Libro l = new Libro(ISBN, Titulo,cantidad,true ,c);
                Librod.crearDato(l);
                int Lid=Librod.buscarID(ISBN);
            
                Autor a = new Autor(Nombre, Apellido, pais,true);
                int id=0;
          
                if(!(Autord.verificadorExistencia(Nombre, Apellido))){
                    Autord.crearDato(a);
                    id=Autord.buscarID(a);
                
                }else{
                    id=Autord.buscarID(a);
                }
                
                if(id>0){
                    l.setId_libros(Lid);
                     a.setId_autor(id); 
                }
               
            
                LibroAutor LA = new LibroAutor(l, a);
                LibroAutord.crearDato(LA); 
            }else{
                JOptionPane.showMessageDialog(null, "Hubo algo mal ", "ERROR",2);
            }
            
            
            
            JOptionPane.showMessageDialog(null,
                    "Datos Registrados"+
                    "\nInformacion:"+
                    "\nTitulo: " + Titulo +
                    "\nISBN: " + ISBN +
                    "\nCategoria: " + Categoria +
                    "\nNombre autor: " + Nombre +
                    "\nApellido autor: " + Apellido +
                    "\nPais autor: "+ pais+
                    "\nCantidad: "+cantidad);

          }
          
        reloadTableL(modeloLibro); 

          
        }else{
             JOptionPane.showMessageDialog(null, "Solo para administradores", "Aviso",3);
        }
    }//GEN-LAST:event_Lregistro_btnActionPerformed

    private void Hedad_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Hedad_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Hedad_txtActionPerformed

    private void Hnombre_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Hnombre_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Hnombre_txtActionPerformed

    private void Hcorreo_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Hcorreo_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Hcorreo_txtActionPerformed

    private void HFiltrar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HFiltrar_btnActionPerformed
         if(!(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Estudiante"))){
        
       
        if (Historial_tbl.getRowSorter() == null) {
        Historial_tbl.setRowSorter(new TableRowSorter<>((DefaultTableModel) Historial_tbl.getModel()));
        }
       TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) Historial_tbl.getRowSorter();

        // 2. Obtener los textos de tus campos
        String nombreBusqueda = Hnombre_txt.getText().toLowerCase();
        String edadBusqueda = Hedad_txt.getText();
        String correoBusqueda = Hcorreo_txt.getText().toLowerCase();

        // 3. Crear la lista de filtros
        List<RowFilter<Object, Object>> filtros = new ArrayList<>();

        if (!nombreBusqueda.isEmpty()) {
         // 0 es la columna Nombre
        filtros.add(RowFilter.regexFilter("(?i)" + nombreBusqueda, 0)); 
        }
        
        if (!edadBusqueda.isEmpty()) {
        // 1 es la columna Edad
        filtros.add(RowFilter.regexFilter(edadBusqueda, 1)); 
        }
        if (!correoBusqueda.isEmpty()) {
        // 2 es la columna Correo
        filtros.add(RowFilter.regexFilter("(?i)" + correoBusqueda, 2)); 
        }

        // 4. Aplicar los filtros
        if (filtros.isEmpty()) {
        sorter.setRowFilter(null);
        } else {
        sorter.setRowFilter(RowFilter.andFilter(filtros));
        }
        Hnombre_txt.setText("");
        Hedad_txt.setText("");
        Hcorreo_txt.setText("");
        
        }else{
            JOptionPane.showMessageDialog(null, "Solo para Empleados", "Aviso",3);
        }
    }//GEN-LAST:event_HFiltrar_btnActionPerformed

    private void Ueditar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Ueditar_btnActionPerformed
        
        DefaultTableModel modeloUsuario = (DefaultTableModel) Usuarios_tbl.getModel();
        if(Usuarios_tbl.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(null, "Seleccion un elemento de la tabla porfavor :>", "ERROR",2);
            return;
        }
        int Id_old=(int) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 0);
        int Rol_old= (int) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 1);
        String Nombre_old=(String) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 2);
        String Apellido_old=(String) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 3);
        String Edad_old=String.valueOf((int) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 4));
        String Telefono_old=(String) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 5);
        String Email_old=(String) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 6);
        String Contra_old=(String) modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 7);
        
        
        
        
        JTextField txtNombre = new JTextField(Nombre_old);
        JTextField txtApellido = new JTextField(Apellido_old);
        JTextField txtEdad = new JTextField(Edad_old);
        JTextField txtTelefono = new JTextField(Telefono_old);
        JTextField txtEmail = new JTextField(Email_old);
        JTextField txtContra = new JTextField(Contra_old);
       
      
     
        

        JPanel panelL = new JPanel(new java.awt.GridLayout(6,2));
     
   
        panelL.add(new JLabel("Nombre:"));
        panelL.add(txtNombre);
        
        panelL.add(new JLabel("Apellido:"));
        panelL.add(txtApellido);
        
        panelL.add(new JLabel("Edad:"));
        panelL.add(txtEdad);
        
        panelL.add(new JLabel("Telefono:"));
        panelL.add(txtTelefono);
        
        panelL.add(new JLabel("Email:"));
        panelL.add(txtEmail);
        
        panelL.add(new JLabel("Contraseña:"));
        panelL.add(txtContra);
        
       
        
        
        
        int resultado = JOptionPane.showConfirmDialog(
                null,
                panelL,
                "Borre y edite los campos",
                JOptionPane.OK_CANCEL_OPTION
        );
         
          if (resultado == JOptionPane.OK_OPTION) {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                int edad = Integer.parseInt(txtEdad.getText());
                String telefono = txtTelefono.getText();
                String email = txtEmail.getText();
                String contra = txtContra.getText();
                Rol roltemp = encontrarrol(Rol_old);
                if(!(nombre.isEmpty() && apellido.isEmpty() && edad<13 && telefono.isEmpty() && email.isEmpty() && contra.isEmpty())){
                  Usuario user= new Usuario(nombre, apellido, edad, telefono, email, contra, true, roltemp);
                 user.setId_usuario(Id_old);
                  Usuariod.actualizarDato(user);
                }else{
                    JOptionPane.showMessageDialog(null, "Hubo un Error", "ERROR",2);
                }
          }
          reloadTable(modeloUsuario);
    }//GEN-LAST:event_Ueditar_btnActionPerformed

    private void Lregistro_btnVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_Lregistro_btnVetoableChange
        
    }//GEN-LAST:event_Lregistro_btnVetoableChange

    private void Ueliminar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Ueliminar_btnActionPerformed
         
        DefaultTableModel modeloUsuario = (DefaultTableModel) Usuarios_tbl.getModel();
        if(Usuarios_tbl.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(null, "Seleccion un elemento de la tabla porfavor :>", "ERROR",2);
            return;
        }
         int id=(int)modeloUsuario.getValueAt(Usuarios_tbl.getSelectedRow(), 0);
         Usuariod.eliminarDato(id);
         reloadTable(modeloUsuario);
    }//GEN-LAST:event_Ueliminar_btnActionPerformed

    private void Leditar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Leditar_btnActionPerformed
       if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
           if(Libros_tbl.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(null, "Seleccion un elemento de la tabla porfavor :>", "ERROR",2);
            return;
            }
        DefaultTableModel modeloLibro = (DefaultTableModel) Libros_tbl.getModel();
        int id_libro_old = (int) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 0);
        String ISBN = (String) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 1);
        String Titulo = (String) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 2);
        String[] nombrecompleto=((String) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 4)).split(" ");
        String nombre = nombrecompleto[0];
        String apellido= nombrecompleto[1];
        String pais =(String) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 5);
        int cantidad = (Integer) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 6);
        List<Categoria>Cat= new LinkedList<>();
        Cat=Categoriad.listarDatos();
        JComboBox<Categoria>cbCategoria= new JComboBox<>();
        for (Categoria categoria : Cat) {
            cbCategoria.addItem(categoria);
        }
       
        JTextField txtTitulo = new JTextField(Titulo);
        JTextField txtISBN = new JTextField(ISBN);
        
        JTextField txtnomnbre = new JTextField(nombre);
        JTextField txtapellido = new JTextField(apellido);
        JTextField txtpais = new JTextField(pais);
        JTextField txtcantidad = new JTextField(cantidad);
        
                
        JPanel panel = new JPanel(new java.awt.GridLayout(10,2));
        
         panel.add(new JLabel("Datos del Libro: "));
         panel.add(new JLabel(" "));
        
         panel.add(new JLabel("Titulo: "));
         panel.add(txtTitulo);
        
         panel.add(new JLabel("ISBN:"));
         panel.add(txtISBN);
        
         panel.add(new JLabel("Categoria:"));
         panel.add(cbCategoria);
         
         panel.add(new JLabel("Cantidad:"));
         panel.add(txtcantidad);
        
         panel.add(new JLabel("Datos del Autor: "));
         panel.add(new JLabel(" "));
        
         panel.add(new JLabel("Nombre :"));
         panel.add(txtnomnbre);
        
         panel.add(new JLabel("Apellido:"));
         panel.add(txtapellido);
        
         panel.add(new JLabel("Pais:"));
         panel.add(txtpais);
         
         
        
        int resultado = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Edite de los campos deseados",
                JOptionPane.OK_CANCEL_OPTION
        );
        
        if(resultado==JOptionPane.OK_OPTION){
            
            String titulo = txtTitulo.getText();
            String isbn = txtISBN.getText();
            Categoria Categoria = (Categoria) cbCategoria.getSelectedItem();
            String Nombre = txtnomnbre.getText();
            String Apellido = txtapellido.getText();
            String Pais = txtpais.getText();
            int cant = Integer.parseInt(txtcantidad.getText());
            if(!(titulo.isEmpty() && isbn.isEmpty() && Categoria.getNombre_categoria().isEmpty() && Nombre.isEmpty() && Apellido.isEmpty() && Pais.isEmpty())){
                 Libro l = new Libro(id_libro_old,isbn, titulo,cant,true, Categoria);
                 Librod.actualizarDato(l);
            
                 Autor a = new Autor(Nombre, Apellido, Pais,true);
                 a.setId_autor(Autord.buscarID(a));
                 Autord.actualizarDato(a);
                
                 LibroAutor LA = new LibroAutor(l, a);
                 LibroAutord.actualizarDato(LA);
            }
           
            
            JOptionPane.showMessageDialog(null,"Datos editados"+
                    "\nInformacion: "+
                    "\nTitulo: " + titulo +
                    "\nISBN: " + isbn +
                    "\nCategoria: " + Categoria +
                    "\nNombre autor: " + Nombre +
                    "\nApellido autor: " + Apellido +
                    "\nPais autor: "+ Pais);
            
        }
        
         reloadTableL(modeloLibro);  
       }else{
           JOptionPane.showMessageDialog(null, "Solo para administradores", "Aviso",3);
       }
        
    }//GEN-LAST:event_Leditar_btnActionPerformed

    private void Leliminar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Leliminar_btnActionPerformed
       
        if(usuariosTipo.getRol().getTipo_rol().equalsIgnoreCase("Administrador")){
            if(Libros_tbl.getSelectedRow()==-1){
               JOptionPane.showMessageDialog(null, "Seleccion un elemento de la tabla porfavor :>", "ERROR",2);
               return; 
            }
        DefaultTableModel modeloLibro = (DefaultTableModel) Libros_tbl.getModel();

        int id_libro_old = (int) modeloLibro.getValueAt(Libros_tbl.getSelectedRow(), 0);
        Librod.eliminarDato(id_libro_old);
            
         reloadTableL(modeloLibro);  
         
       }else{
         JOptionPane.showMessageDialog(null, "Solo para administradores", "Aviso",3);
       }
          
    }//GEN-LAST:event_Leliminar_btnActionPerformed

    private void Psolicitar_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Psolicitar_btnActionPerformed
       DefaultTableModel modeloPrestamo = (DefaultTableModel) tbl_Prestamos.getModel();
        String codigo = PUcodigo_txt.getText();
       String nombre= PUnombre_txt.getText();
       int edad= Integer.parseInt(PUedad_txt.getText());
       String isbn = PLisbn_txt.getText();
       String titulo=PLtitulo_txt.getText();
       int numerodeDias=8;
       
       if(!(codigo.isEmpty() && nombre.isEmpty() && edad<13)){
            int idUser=Estudianted.buscaridUserporCodigo(codigo);
            System.out.println("id de usuario:"+idUser);
       
            Usuario U = Usuariod.buscarporID(idUser);
       
            LocalDate fecha_inicio= LocalDate.now();
            LocalDate fecha_limite = fecha_inicio.plusDays(numerodeDias);
            Prestamo P = new Prestamo(fecha_inicio, fecha_limite, null, true, U);
            Prestamod.crearDato(P);
       
            int id_prestamo=Prestamod.obtenerUltimoIdPrestamo();
            P.setId_prestamos(id_prestamo);
       
            int id_libro=Librod.buscarID(isbn);
            Libro L = Librod.buscarporID(id_libro);
       
            DetallePrestamo DP = new DetallePrestamo(L, P); 
            DetallePrestamod.crearDato(DP);
        }
        reloadTableDP(modeloPrestamo);
    }//GEN-LAST:event_Psolicitar_btnActionPerformed

    private void PUcodigo_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PUcodigo_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PUcodigo_txtActionPerformed

    private void PdevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PdevolverActionPerformed
       
        DefaultTableModel modeloPrestamo = (DefaultTableModel) tbl_Prestamos.getModel();

            if(tbl_Prestamos.getSelectedRow()==-1){
               JOptionPane.showMessageDialog(null, "Seleccion un elemento de la tabla porfavor :>", "ERROR",2);
               return; 
            }
            
            int idPrestamo = (int) modeloPrestamo.getValueAt(tbl_Prestamos.getSelectedRow(), 3);

            // 2. Crear un objeto préstamo temporal solo para asociarlo a la multa
            Prestamo prestamoRef = new Prestamo();
            prestamoRef.setId_prestamos(idPrestamo);

            LocalDate fechaLimite = (LocalDate) modeloPrestamo.getValueAt(tbl_Prestamos.getSelectedRow(), 4);
            LocalDate hoy = LocalDate.now();

            // 3. Si hay retraso, crear la multa correctamente
            if (hoy.isAfter(fechaLimite)) {
                double montoMulta = 50.00;
                // Pasamos 'prestamoRef' en lugar de 'null'
                Multa nuevaMulta = new Multa(montoMulta, "Retraso", false, hoy, prestamoRef);
    
                Multad.crearDato(nuevaMulta); 
                JOptionPane.showMessageDialog(null, "Préstamo entregado tarde. Se generó multa.");
            }

            // 4. Ejecutar la actualización (devolución)
            Prestamod.eliminarDato(idPrestamo);
            reloadTableDP(modeloPrestamo);
       
    }//GEN-LAST:event_PdevolverActionPerformed

    private void cerrar_pnl1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cerrar_pnl1MouseClicked
        panelCambiante_ptbl.setSelectedIndex(7);
        int opcion= JOptionPane.showConfirmDialog(this, 
                "Estas seguro que deseas cerrar sesión",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if(opcion == JOptionPane.YES_OPTION){
            for(java.awt.Window window : java.awt.Window.getWindows()){
                window.dispose();
            }
        }else{
            panelCambiante_ptbl.setSelectedIndex(0);
        }
    }//GEN-LAST:event_cerrar_pnl1MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        panelCambiante_ptbl.setSelectedIndex(6);
        
    }//GEN-LAST:event_jLabel8MouseClicked

    private void btn_buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_buscarActionPerformed
       // Limpiar la tabla antes de buscar
        DefaultTableModel modelo = (DefaultTableModel) Libros_tbl.getModel();
        modelo.setRowCount(0); 

        // Llamar al método recursivo
        String busqueda = txtTitulo.getText().trim();
        buscarRecursivo(LibroAutorbd, busqueda, 0, modelo);
    }//GEN-LAST:event_btn_buscarActionPerformed

    private void btn_pagarMultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_pagarMultaActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tbl_multas.getModel();
        
        int filaSeleccionada = tbl_multas.getSelectedRow();
    
        if (filaSeleccionada != -1) {
     
            int idMulta = (int) tbl_multas.getValueAt(filaSeleccionada, 2);
        
      
            boolean estadoActual = (boolean) tbl_multas.getValueAt(filaSeleccionada,4);
        
            if (estadoActual) {
                JOptionPane.showMessageDialog(null, "Esta multa ya está pagada.");
                return;
            }

           
            Multa m = new Multa();
            m.setId_multa(idMulta);
            m.setEstado_pago(true);
            m.setDetalle_multa("sin multa");
            m.setFecha_pago(LocalDate.now()); 

      
            Multad.actualizarDato(m);
        
        
            reloadTableM(modelo);
            JOptionPane.showMessageDialog(null, "Pago registrado con éxito.");
        
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione una fila primero.");
        }
    }//GEN-LAST:event_btn_pagarMultaActionPerformed

    private void buscarRecursivo(List<LibroAutor> lista, String busqueda, int index, DefaultTableModel modelo) {
   
        if (index >= lista.size()) return;

        LibroAutor la = lista.get(index);
   
        if (la.getLibro().getTitulo().toLowerCase().contains(busqueda.toLowerCase())) {
            modelo.addRow(new Object[]{
                la.getLibro().getId_libros(),
                la.getLibro().getISBN(),
                la.getLibro().getTitulo(),
                la.getLibro().getCategoria().getNombre_categoria(),
                la.getAutor().getNombre() + " " + la.getAutor().getApellido(),
                la.getAutor().getPais(),
                la.getLibro().getCantidad_disponible(),
                la.getLibro().getActivoString()
            });
        }
        
        buscarRecursivo(lista, busqueda, index + 1, modelo);
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu_general.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu_general.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu_general.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu_general.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu_general().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton HFiltrar_btn;
    private javax.swing.JTextField Hcorreo_txt;
    private javax.swing.JTextField Hedad_txt;
    private javax.swing.JTable Historial_tbl;
    private javax.swing.JTextField Hnombre_txt;
    private javax.swing.JButton Leditar_btn;
    private javax.swing.JButton Leliminar_btn;
    private javax.swing.JTable Libros_tbl;
    private javax.swing.JButton Lregistro_btn;
    private javax.swing.JTextField PLisbn_txt;
    private javax.swing.JTextField PLtitulo_txt;
    private javax.swing.JTextField PUcodigo_txt;
    private javax.swing.JTextField PUedad_txt;
    private javax.swing.JTextField PUnombre_txt;
    private javax.swing.JButton Pdevolver;
    private javax.swing.JButton Psolicitar_btn;
    private javax.swing.JButton Ueditar_btn;
    private javax.swing.JButton Ueliminar_btn;
    private javax.swing.JButton Uregistro_btn;
    private javax.swing.JTable Usuarios_tbl;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_pagarMulta;
    private javax.swing.JLabel cargoUser_lbl;
    private javax.swing.JPanel cerrar_pnl;
    private javax.swing.JPanel cerrar_pnl1;
    private javax.swing.JPanel historial_pnl;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JPanel jPanel52;
    private javax.swing.JPanel jPanel53;
    private javax.swing.JPanel jPanel54;
    private javax.swing.JPanel jPanel55;
    private javax.swing.JPanel jPanel56;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JPanel libros_pnl;
    private javax.swing.JLabel nombreUser_lbl;
    private javax.swing.JTabbedPane panelCambiante_ptbl;
    private javax.swing.JPanel prestamos_pnl;
    private javax.swing.JPanel reportes_pnl;
    private javax.swing.JTable tbl_Prestamos;
    private javax.swing.JTable tbl_multas;
    private javax.swing.JTextField txtTitulo;
    private javax.swing.JLabel udadUser_lbl;
    private javax.swing.JPanel usarios_pnl;
    private javax.swing.JPanel yo_pnl;
    // End of variables declaration//GEN-END:variables
}
