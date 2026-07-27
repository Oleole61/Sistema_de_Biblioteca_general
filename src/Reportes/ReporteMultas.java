package reportes;

import dao.DAO_Multa;
import modelo.Multa;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReporteMultas extends JFrame {

    private DAO_Multa multaDao;

    public ReporteMultas() {
        this.multaDao = new DAO_Multa();
        
        setTitle("Reporte Estadístico - Control de Multas");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // ==========================================
        // 1. OBTENCIÓN Y PROCESAMIENTO DE LOS DATOS
        // ==========================================
        List<Multa> todasLasMultas = multaDao.listarDatos();
        Map<String, Double> deudasPorUsuario = new HashMap<>();
        
        double dineroTotalPendiente = 0;
        int usuariosConMultas = 0;
        
        if (todasLasMultas != null) {
            for (Multa m : todasLasMultas) {
                // Solo procesamos las multas que NO han sido pagadas (estado_pago == false)
                if (m != null && !m.getEstado_pago() && m.getPrestamo() != null && m.getPrestamo().getUsuario() != null) {
                    String usuarioStr = m.getPrestamo().getUsuario().getNombre() + " " + m.getPrestamo().getUsuario().getApellido();
                    double monto = m.getMonto();
                    
                    deudasPorUsuario.put(usuarioStr, deudasPorUsuario.getOrDefault(usuarioStr, 0.0) + monto);
                    dineroTotalPendiente += monto;
                }
            }
            usuariosConMultas = deudasPorUsuario.size();
        }

        // ==========================================
        // 2. PANEL SUPERIOR: KPIs DE CONTROL FINANCIERO
        // ==========================================
        JPanel panelResumen = new JPanel(new GridLayout(1, 2, 10, 0));
        panelResumen.setBorder(BorderFactory.createTitledBorder("Análisis de Cartera Vencida"));
        panelResumen.setBackground(Color.WHITE);

        // CORREGIDO: Se cambió "%.2Fi" y el .replace() por "%.2f"
        JLabel lblTotalDinero = new JLabel("💰 Total de Dinero por Cobrar: $" + String.format("%.2f", dineroTotalPendiente), SwingConstants.CENTER);
        lblTotalDinero.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalDinero.setForeground(new Color(180, 40, 40)); // Texto en rojo para alertar deuda

        JLabel lblTotalUsuarios = new JLabel("👥 Deudores Activos: " + usuariosConMultas, SwingConstants.CENTER);
        lblTotalUsuarios.setFont(new Font("Arial", Font.BOLD, 14));

        panelResumen.add(lblTotalDinero);
        panelResumen.add(lblTotalUsuarios);

        // ==========================================
        // 3. CREACIÓN DE LOS DATASETS
        // ==========================================
        DefaultCategoryDataset datasetBarras = new DefaultCategoryDataset();
        DefaultPieDataset datasetPastel = new DefaultPieDataset();

        for (Map.Entry<String, Double> entrada : deudasPorUsuario.entrySet()) {
            // dataset para ver montos exactos por persona
            datasetBarras.addValue(entrada.getValue(), "Monto Debido ($)", entrada.getKey());
            // dataset para ver quién representa el mayor porcentaje de deuda de la biblioteca
            datasetPastel.setValue(entrada.getKey(), entrada.getValue());
        }

        // ==========================================
        // 4. CONSTRUCCIÓN DE LOS GRÁFICOS
        // ==========================================
        JFreeChart graficoBarras = ChartFactory.createBarChart(
                "Montos de Deuda por Alumno", 
                "Usuarios en Mora", "Deuda ($)", 
                datasetBarras, PlotOrientation.VERTICAL, false, true, false
        );
        ChartPanel panelChartBarras = new ChartPanel(graficoBarras);

        JFreeChart graficoPastel = ChartFactory.createPieChart(
                "Distribución de la Deuda Total", 
                datasetPastel, true, true, false
        );
        ChartPanel panelChartPastel = new ChartPanel(graficoPastel);

        // ==========================================
        // 5. DISTRIBUCIÓN EN LA VENTANA
        // ==========================================
        JPanel panelGraficos = new JPanel(new GridLayout(1, 2, 15, 0));
        panelGraficos.add(panelChartBarras);
        panelGraficos.add(panelChartPastel);

        getContentPane().setLayout(new BorderLayout(10, 10));
        getContentPane().add(panelResumen, BorderLayout.NORTH);
        getContentPane().add(panelGraficos, BorderLayout.CENTER);
    }
}