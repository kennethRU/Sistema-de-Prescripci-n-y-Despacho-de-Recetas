package recetas.presentation.despacho;

import recetas.logic.Receta;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class View {
    public JPanel panel;
    public JLabel IdLabel;
    public JTextField paceinteTxt;
    public JButton buscarBtn;
    public JButton procesoBtn;
    public JButton alistarBtn;
    public JButton entregarBtn;
    public JTable tablaRecetas;
    public JScrollPane scrollRecetas;

    private DespachoTableModel modeloTabla;
    private Controller controller;

    public View() {
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Despacho",
                TitledBorder.LEFT, TitledBorder.TOP));

        initTableModel();
        initListeners();
    }

    private void initTableModel() {
        int[] cols = {
                DespachoTableModel.ID,
                DespachoTableModel.PACIENTE,
                DespachoTableModel.FECHA_RETIRO,
                DespachoTableModel.ESTADO
        };
        modeloTabla = new DespachoTableModel(cols, new ArrayList<>());
        tablaRecetas.setModel(modeloTabla);
    }

    private void initListeners() {
        buscarBtn.addActionListener(e -> {
            if (!paceinteTxt.getText().isBlank()) {
                controller.buscarRecetasPorPaciente(paceinteTxt.getText().trim());
            } else {
                JOptionPane.showMessageDialog(panel, "Ingrese el ID del paciente.");
            }
        });

        procesoBtn.addActionListener(e -> controller.cambiarEstadoSeleccionado("proceso"));
        alistarBtn.addActionListener(e -> controller.cambiarEstadoSeleccionado("lista"));
        entregarBtn.addActionListener(e -> controller.cambiarEstadoSeleccionado("entregada"));
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public JPanel getPanel() {
        return panel;
    }

    public String getPacienteId() {
        return paceinteTxt.getText().trim();
    }

    public int getRecetaSeleccionadaIndex() {
        return tablaRecetas.getSelectedRow();
    }

    public void actualizarTabla(List<Receta> recetas) {
        modeloTabla.setRows(recetas);
    }
}
