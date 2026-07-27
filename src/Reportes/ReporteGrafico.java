package reportes;

import Servicios.LibroServicio;
import modelo.LibroAutor;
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

public class ReporteGrafico extends JFrame {

    private LibroServicio libroServicio;

    public ReporteGrafico(LibroServicio servicio) {
        this.libroServicio = servicio;
        
        // Configuración básica de la ventana
        setTitle("Reporte Estadístico - Control de Inventario");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // ==========================================
        // 1. OBTENCIÓN Y PROCESAMIENTO DE LOS DATOS
        // ==========================================
        List<LibroAutor> libros = libroServicio.obtenerLibroActivos();
        Map<String, Integer> conteoCategorias = new HashMap<>();
        int totalLibrosGlobal = 0;
        
        if (libros != null) {
            for (LibroAutor la : libros) {
                if (la.getLibro() != null && la.getLibro().getCategoria() != null) {
                    String categoria = la.getLibro().getCategoria().getNombre_categoria();
                    int cantidad = la.getLibro().getCantidad_disponible();
                    
                    // Sumamos las cantidades por categoría
                    conteoCategorias.put(categoria, conteoCategorias.getOrDefault(categoria, 0) + cantidad);
                    totalLibrosGlobal += cantidad;
                }
            }
        }

        // ==========================================
        // 2. PANEL SUPERIOR: INFORMACIÓN DE VALOR (KPIs)
        // ==========================================
        JPanel panelResumen = new JPanel(new GridLayout(1, 2, 10, 0));
        panelResumen.setBorder(BorderFactory.createTitledBorder("Resumen General de Inventario"));
        panelResumen.setBackground(Color.WHITE);

        JLabel lblTotalLibros = new JLabel("📚 Total de Ejemplares Disponibles: " + totalLibrosGlobal, SwingConstants.CENTER);
        lblTotalLibros.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel lblTotalCategorias = new JLabel("🏷️ Categorías Registradas: " + conteoCategorias.size(), SwingConstants.CENTER);
        lblTotalCategorias.setFont(new Font("Arial", Font.BOLD, 14));

        panelResumen.add(lblTotalLibros);
        panelResumen.add(lblTotalCategorias);

        // ==========================================
        // 3. CREACIÓN DE LOS DATASETS PARA JFREECHART
        // ==========================================
        DefaultCategoryDataset datasetBarras = new DefaultCategoryDataset();
        DefaultPieDataset datasetPastel = new DefaultPieDataset();

        for (Map.Entry<String, Integer> entrada : conteoCategorias.entrySet()) {
            // Llenamos datos de barras (Valor, Serie, Categoría)
            datasetBarras.addValue(entrada.getValue(), "Ejemplares", entrada.getKey());
            // Llenamos datos de pastel (Categoría, Valor)
            datasetPastel.setValue(entrada.getKey(), entrada.getValue());
        }

        // ==========================================
        // 4. CONSTRUCCIÓN DE LOS GRÁFICOS
        // ==========================================
        // Gráfico de Barras
        JFreeChart graficoBarras = ChartFactory.createBarChart(
                "Cantidad de Libros por Categoría", 
                "Categorías", "Cantidad", 
                datasetBarras, PlotOrientation.VERTICAL, false, true, false
        );
        ChartPanel panelChartBarras = new ChartPanel(graficoBarras);

        // Gráfico de Pastel
        JFreeChart graficoPastel = ChartFactory.createPieChart(
                "Distribución Porcentual del Catálogo", 
                datasetPastel, true, true, false
        );
        ChartPanel panelChartPastel = new ChartPanel(graficoPastel);

        // ==========================================
        // 5. DISTRIBUCIÓN EN LA VENTANA (LAYOUTS)
        // ==========================================
        // Creamos un panel central dividido en dos (Izquierda Barras, Derecha Pastel)
        JPanel panelGraficos = new JPanel(new GridLayout(1, 2, 15, 0));
        panelGraficos.add(panelChartBarras);
        panelGraficos.add(panelChartPastel);

        // Agregamos todo al contenedor principal de la ventana
        getContentPane().setLayout(new BorderLayout(10, 10));
        getContentPane().add(panelResumen, BorderLayout.NORTH); // El cuadro de texto arriba
        getContentPane().add(panelGraficos, BorderLayout.CENTER); // Los dos gráficos al centro
    }
}   