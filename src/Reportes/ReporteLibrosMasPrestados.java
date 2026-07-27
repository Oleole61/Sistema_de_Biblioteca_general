package reportes;

import dao.DAO_DetallePrestamo;
import modelo.DetallePrestamo;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReporteLibrosMasPrestados extends JFrame {

    private DAO_DetallePrestamo detallePrestamoDao;

    public ReporteLibrosMasPrestados() {
        this.detallePrestamoDao = new DAO_DetallePrestamo();
        
        setTitle("Reporte Estadístico - Libros Más Solicitados");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // ==========================================
        // 1. OBTENCIÓN Y PROCESAMIENTO DE LOS DATOS
        // ==========================================
        List<DetallePrestamo> todosLosDetalles = detallePrestamoDao.listarDatos();
        Map<String, Integer> conteoPrestamosLibro = new HashMap<>();
        int totalTransacciones = 0;

        if (todosLosDetalles != null) {
            for (DetallePrestamo dp : todosLosDetalles) {
                if (dp.getLibro() != null) {
                    String tituloLibro = dp.getLibro().getTitulo();
                    
                    // Contamos +1 por cada vez que el libro aparece en un contrato de préstamo
                    conteoPrestamosLibro.put(tituloLibro, conteoPrestamosLibro.getOrDefault(tituloLibro, 0) + 1);
                    totalTransacciones++;
                }
            }
        }

        // ==========================================
        // 2. PANEL SUPERIOR: KPIs DE POPULARIDAD
        // ==========================================
        JPanel panelResumen = new JPanel(new GridLayout(1, 2, 10, 0));
        panelResumen.setBorder(BorderFactory.createTitledBorder("Métricas de Lectura"));
        panelResumen.setBackground(Color.WHITE);

        JLabel lblTotalPrestamos = new JLabel("🔥 Total de Préstamos Históricos Realizados: " + totalTransacciones, SwingConstants.CENTER);
        lblTotalPrestamos.setFont(new Font("Arial", Font.BOLD, 14));

        String libroMasPopular = "Ninguno";
        int maxPrestamos = 0;
        for (Map.Entry<String, Integer> e : conteoPrestamosLibro.entrySet()) {
            if (e.getValue() > maxPrestamos) {
                maxPrestamos = e.getValue();
                libroMasPopular = e.getKey();
            }
        }

        JLabel lblMasPopular = new JLabel("⭐ Obra Más Solicitada: " + libroMasPopular + " (" + maxPrestamos + " veces)", SwingConstants.CENTER);
        lblMasPopular.setFont(new Font("Arial", Font.BOLD, 14));
        lblMasPopular.setForeground(new Color(30, 120, 30));

        panelResumen.add(lblTotalPrestamos);
        panelResumen.add(lblMasPopular);

        // ==========================================
        // 3. CREACIÓN DEL DATASET (BARRAS HORIZONTALES)
        // ==========================================
        DefaultCategoryDataset datasetBarras = new DefaultCategoryDataset();

        // Agregamos los libros al dataset
        for (Map.Entry<String, Integer> entrada : conteoPrestamosLibro.entrySet()) {
            datasetBarras.addValue(entrada.getValue(), "Préstamos", entrada.getKey());
        }

        // ==========================================
        // 4. CONSTRUCCIÓN DEL GRÁFICO (HORIZONTAL)
        // ==========================================
        // Usamos PlotOrientation.HORIZONTAL para que los títulos largos de los libros se lean perfectamente de arriba a abajo
        JFreeChart graficoBarras = ChartFactory.createBarChart(
                "Ranking de Lectura (Popularidad de Títulos)", 
                "Títulos de Libros", "Veces Prestado", 
                datasetBarras, PlotOrientation.HORIZONTAL, false, true, false
        );
        ChartPanel panelChartBarras = new ChartPanel(graficoBarras);

        // ==========================================
        // 5. DISTRIBUCIÓN EN LA VENTANA
        // ==========================================
        getContentPane().setLayout(new BorderLayout(10, 10));
        getContentPane().add(panelResumen, BorderLayout.NORTH);
        getContentPane().add(panelChartBarsWrapper(panelChartBarras), BorderLayout.CENTER);
    }

    // Método de soporte para meter el gráfico en un Scroll por si tienes demasiados libros registrados
    private JComponent panelChartBarsWrapper(ChartPanel chartPanel) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(chartPanel, BorderLayout.CENTER);
        return p;
    }
}