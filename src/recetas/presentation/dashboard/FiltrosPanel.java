package recetas.presentation.dashboard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.Month;
import java.util.Map;

public class FiltrosPanel extends JPanel {
    private JComboBox<String> medicamentoCombo;
    private JTable tablaMedicamentos;
    private JSpinner desdeSpinner;
    private JSpinner hastaSpinner;

    public FiltrosPanel() {
        setLayout(new GridLayout(3, 1));

        JPanel fechasPanel = new JPanel(new GridLayout(2, 2));
        fechasPanel.setBorder(BorderFactory.createTitledBorder("Fechas"));

        fechasPanel.add(new JLabel("Desde:"));
        desdeSpinner = new JSpinner(new SpinnerDateModel());
        fechasPanel.add(desdeSpinner);

        fechasPanel.add(new JLabel("Hasta:"));
        hastaSpinner = new JSpinner(new SpinnerDateModel());
        fechasPanel.add(hastaSpinner);

        add(fechasPanel);

        JPanel medicamentoPanel = new JPanel(new BorderLayout());
        medicamentoPanel.setBorder(BorderFactory.createTitledBorder("Medicamento"));

        medicamentoCombo = new JComboBox<>(new String[]{"Acetaminofen", "Amoxicilina"});
        medicamentoPanel.add(medicamentoCombo, BorderLayout.NORTH);

        add(medicamentoPanel);

        JPanel tablaPanel = new JPanel(new BorderLayout());
        tablaPanel.setBorder(BorderFactory.createTitledBorder("Cantidad por Mes"));

        tablaMedicamentos = new JTable(new DefaultTableModel(
                new Object[][]{
                        {"Agosto", 45},
                        {"Septiembre", 25},
                        {"Octubre", 50}
                },
                new String[]{"Mes", "Cantidad"}
        ));
        tablaPanel.add(new JScrollPane(tablaMedicamentos), BorderLayout.CENTER);

        add(tablaPanel);
    }

    public String getMedicamentoSeleccionado() {
        return (String) medicamentoCombo.getSelectedItem();
    }

    public JTable getTablaMedicamentos() {
        return tablaMedicamentos;
    }

    public void actualizarTablaMedicamentos(Map<Month, Integer> datos) {
        DefaultTableModel model = (DefaultTableModel) tablaMedicamentos.getModel();
        model.setRowCount(0);

        for (Map.Entry<Month, Integer> entry : datos.entrySet()) {
            model.addRow(new Object[]{entry.getKey().name(), entry.getValue()});
        }
    }
    public JSpinner getDesdeSpinner() {
        return desdeSpinner;
    }

    public JSpinner getHastaSpinner() {
        return hastaSpinner;
    }
    public void addFiltroListener(ActionListener listener) {
        medicamentoCombo.addActionListener(listener);
        desdeSpinner.addChangeListener(e -> listener.actionPerformed(new ActionEvent(desdeSpinner, ActionEvent.ACTION_PERFORMED, "fechaDesde")));
        hastaSpinner.addChangeListener(e -> listener.actionPerformed(new ActionEvent(hastaSpinner, ActionEvent.ACTION_PERFORMED, "fechaHasta")));
    }
}
