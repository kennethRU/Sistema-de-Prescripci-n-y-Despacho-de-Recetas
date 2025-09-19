package recetas.presentation.dashboard;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.time.Month;
import java.util.Map;

public class ChartsPanel extends JPanel {
    private final DefaultCategoryDataset lineDataset = new DefaultCategoryDataset();
    private final DefaultPieDataset pieDataset = new DefaultPieDataset();

    public ChartsPanel(JPanel graficoLineas, JPanel graficoPastel) {
        JFreeChart lineChart = ChartFactory.createLineChart("Medicamentos por Mes", "Mes", "Cantidad", lineDataset);
        graficoLineas.setLayout(new BorderLayout());
        graficoLineas.add(new ChartPanel(lineChart), BorderLayout.CENTER);

        JFreeChart pieChart = ChartFactory.createPieChart("Recetas por Estado", pieDataset, true, true, false);
        graficoPastel.setLayout(new BorderLayout());
        graficoPastel.add(new ChartPanel(pieChart), BorderLayout.CENTER);
    }

    public void actualizarGraficoComparativo(Map<String, Map<Month, Integer>> datos) {
        lineDataset.clear();
        for (Map.Entry<String, Map<Month, Integer>> medicamento : datos.entrySet()) {
            String nombre = medicamento.getKey();
            for (Map.Entry<Month, Integer> entry : medicamento.getValue().entrySet()) {
                String mes = entry.getKey().name().substring(0, 3);
                lineDataset.addValue(entry.getValue(), nombre, mes);
            }
        }
    }

    public void actualizarPastel(Map<String, Long> datos) {
        pieDataset.clear();
        for (Map.Entry<String, Long> entry : datos.entrySet()) {
            pieDataset.setValue(entry.getKey(), entry.getValue());
        }
    }
}
