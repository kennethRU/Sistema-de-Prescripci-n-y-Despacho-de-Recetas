package recetas.presentation.historico;

import recetas.Application;
import recetas.logic.Receta;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class View {
    public JPanel panel;
    public JLabel buscarPaciente;
    public JTextField buscarPacTxt;
    public JButton buscarButton;
    public JLabel estadoLabel;
    public JComboBox<String> estadoBox;
    public JButton detallesBtn;
    public JTable tablaRecetas;

    private HistoricoTableModel tableModel;
    private Controller controller;

    public View() {
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Historico de recetas",
                TitledBorder.LEFT, TitledBorder.TOP));

        initTableModel();
        initListeners();
        setButtonIcon(buscarButton, "/resources/buscar.png");
        setButtonIcon(detallesBtn,"/resources/detalles.png");
    }

    private void initTableModel() {
        int[] cols = {
                HistoricoTableModel.ID,
                HistoricoTableModel.PACIENTE,
                HistoricoTableModel.FECHA_RETIRO,
                HistoricoTableModel.ESTADO
        };
        tableModel = new HistoricoTableModel(cols, new ArrayList<>());
        tablaRecetas.setModel(tableModel);
    }

    private void initListeners() {
        buscarButton.addActionListener(e -> {
            String criterio = buscarPacTxt.getText().trim();
            String estado = (String) estadoBox.getSelectedItem();
            controller.buscarRecetas(criterio, estado);
        });

        detallesBtn.addActionListener(e -> {
            int index = tablaRecetas.getSelectedRow();
            if (index >= 0) {
                Receta r = tableModel.getRowAt(index);
                controller.mostrarDetalles(r);
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione una receta.");
            }
        });
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        model.addPropertyChangeListener(evt -> {
            if (Model.RECETAS.equals(evt.getPropertyName())) {
                actualizarTabla(model.getRecetas());
            }
        });
        actualizarTabla(model.getRecetas());
    }

    public JPanel getPanel() {
        return panel;
    }

    public void actualizarTabla(List<Receta> recetas) {
        tableModel.setRows(recetas);
    }

    private void setButtonIcon(JButton button, String resourcePath) {
        URL url = Application.class.getResource(resourcePath);
        if (url != null) {
            ImageIcon iconoOriginal = new ImageIcon(url);
            Image img = iconoOriginal.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(img));
        } else {
            System.err.println("No se encontró el recurso: " + resourcePath);
        }
    }
}