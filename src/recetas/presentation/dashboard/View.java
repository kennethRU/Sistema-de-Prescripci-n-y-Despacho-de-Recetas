package recetas.presentation.dashboard;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.time.Month;
import java.util.Date;
import java.util.Map;

public class View {
    public JPanel panel;
    public JPanel panelGraficos;
    public JPanel graficoLineas;
    public JPanel graficoPastel;
    public JPanel panelDatos;

    public JLabel labelTituloF;
    public JLabel desdeLabel;
    public JLabel hastaLabel;
    public JLabel medicamentosLabel;

    public JComboBox<String> medicamento;
    public JTable tablaMedicamentos;
    public DatePicker calendarioDesde;
    public DatePicker calendarioHasta;

    private Controller controller;
    private Model model;
    private ChartsPanel dashboardPanel;

    public View() {
        dashboardPanel = new ChartsPanel(graficoLineas, graficoPastel);

        if (calendarioDesde != null) {
            calendarioDesde.setDate(java.time.LocalDate.now().minusMonths(1));
        }
        if (calendarioHasta != null) {
            calendarioHasta.setDate(java.time.LocalDate.now());
        }

        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Dashboard",
                TitledBorder.LEFT, TitledBorder.TOP));
        panelGraficos.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Gráficos",
                TitledBorder.LEFT, TitledBorder.TOP));
        panelDatos.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Datos",
                TitledBorder.LEFT, TitledBorder.TOP));
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
        medicamento.removeAllItems();
        for (String nombre : model.getListaMedicamentos()) {
            medicamento.addItem(nombre);
        }
    }

    public void actualizarTablaComparativa(Map<String, Map<Month, Integer>> datos) {
        var tableModel = (javax.swing.table.DefaultTableModel) tablaMedicamentos.getModel();
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new String[]{"Medicamento", "Mes", "Cantidad"});

        for (Map.Entry<String, Map<Month, Integer>> medicamento : datos.entrySet()) {
            String nombre = medicamento.getKey();
            for (Map.Entry<Month, Integer> entry : medicamento.getValue().entrySet()) {
                tableModel.addRow(new Object[]{nombre, entry.getKey().name(), entry.getValue()});
            }
        }
    }

    public JComboBox<String> getMedicamentoCombo() {
        return medicamento;
    }

    public DatePicker getCalendarioDesde() {
        return calendarioDesde;
    }

    public DatePicker getCalendarioHasta() {
        return calendarioHasta;
    }

    public ChartsPanel getDashboardPanel() {
        return dashboardPanel;
    }

    public JTable getTablaMedicamentos() {
        return tablaMedicamentos;
    }

    public JPanel getPanel() {
        return panel;
    }
}

