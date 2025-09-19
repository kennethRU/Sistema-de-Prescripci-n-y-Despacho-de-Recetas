package recetas.presentation.catalogos.farmaceutas;

import recetas.logic.Farmaceuta;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class View extends JPanel {
    private Controller controller;
    private Model model;

    public JPanel panel;
    public JLabel IdLabel;
    public JTextField Idtxt;
    public JLabel NombreLabel;
    public JTextField Nombretxt;
    public JLabel ClaveLabel;
    public JTextField Clavetxt;
    public JButton agregarButton;
    public JButton eliminarButton;
    public JButton modificarButton;
    public JTable FarmaTable;
    public JPanel FarmaPanel;
    private JPanel buscar;
    private JLabel busquedaLabel;
    private JTextField busquedaTextField4;
    private JButton buscarButton;

    private FarmaceutaTableModel farmaceutaTableModel;

    public View() {
        FarmaPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Listado",
                TitledBorder.LEFT, TitledBorder.TOP));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Farmaceuta",
                TitledBorder.LEFT, TitledBorder.TOP));
        buscar.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Búsqueda",
                TitledBorder.LEFT, TitledBorder.TOP));

        this.add(panel);

        initTableModel();
        initListeners();
    }

    private void initTableModel() {
        int[] cols = {
                FarmaceutaTableModel.ID,
                FarmaceutaTableModel.NOMBRE,
                FarmaceutaTableModel.CLAVE
        };
        farmaceutaTableModel = new FarmaceutaTableModel(cols, new ArrayList<>());
        FarmaTable.setModel(farmaceutaTableModel);
    }

    public JPanel getPanel() {
        return panel;
    }

    private boolean validarCampos(boolean validarId, boolean validarNombre, boolean validarClave) {
        boolean todoOk = true;

        if (validarId) Idtxt.setBackground(Color.WHITE);
        if (validarNombre) Nombretxt.setBackground(Color.WHITE);
        if (validarClave) Clavetxt.setBackground(Color.WHITE);

        if (validarId && Idtxt.getText().trim().isEmpty()) {
            Idtxt.setBackground(Color.PINK);
            todoOk = false;
        }
        if (validarNombre && Nombretxt.getText().trim().isEmpty()) {
            Nombretxt.setBackground(Color.PINK);
            todoOk = false;
        }
        if (validarClave && Clavetxt.getText().trim().isEmpty()) {
            Clavetxt.setBackground(Color.PINK);
            todoOk = false;
        }

        return todoOk;
    }

    private void initListeners() {
        agregarButton.addActionListener(e -> {
            if (validarCampos(true, true, true)) {
                controller.agregarFarmaceuta(
                        Idtxt.getText().trim(),
                        Nombretxt.getText().trim(),
                        Clavetxt.getText().trim()
                );
                limpiarCampos();
            }
        });
        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) {
                    controller.buscarPorNombreOID(busquedaTextField4.getText());
                }
            }
        });
        eliminarButton.addActionListener(e -> {
            int row = FarmaTable.getSelectedRow();
            if (row >= 0) {
                Farmaceuta f = model.getFarmaceutas().get(row);
                controller.eliminarFarmaceuta(f);
            }
        });

        modificarButton.addActionListener(e -> {
            int row = FarmaTable.getSelectedRow();
            if (row >= 0) {
                Farmaceuta f = model.getFarmaceutas().get(row);
                if (validarCampos(false, true, true)) {
                    f.setNombre(Nombretxt.getText().trim());
                    f.setClave(Clavetxt.getText().trim());
                    controller.modificarFarmaceuta(f);
                    limpiarCampos();
                }
            }
        });
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
        model.addPropertyChangeListener(evt -> {
            if (Model.FARMACEUTAS.equals(evt.getPropertyName())) {
                actualizarTabla(model.getFarmaceutas());
            }
        });
        actualizarTabla(model.getFarmaceutas());
    }

    public void actualizarTabla(List<Farmaceuta> lista) {
        farmaceutaTableModel.setRows(lista);
    }

    private void limpiarCampos() {
        Idtxt.setText("");
        Nombretxt.setText("");
        Clavetxt.setText("");

        Idtxt.setBackground(Color.WHITE);
        Nombretxt.setBackground(Color.WHITE);
        Clavetxt.setBackground(Color.WHITE);
    }
}