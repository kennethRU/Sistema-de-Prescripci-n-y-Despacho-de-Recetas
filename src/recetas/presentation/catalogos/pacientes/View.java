package recetas.presentation.catalogos.pacientes;

import recetas.logic.Medico;
import recetas.logic.Paciente;
import recetas.logic.Service;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;

public class View extends JPanel implements PropertyChangeListener {

    private Controller controller;
    private Model model;

    public JPanel panel1;
    public JPanel PacienteInfo;
    public JPanel BuscarPacientePanel;
    public JPanel TablaPacientesPanel;

    public JLabel IDLabel;
    public JLabel NombreLabel;
    public JLabel FechaNacimientoLabel;
    public JLabel TelefonoLabel;

    public JTextField IDtextField1;
    public JTextField NombretextField2;
    public JTextField FechaNacimientotextField3;
    public JTextField TelefonotextField4;

    public JLabel IDBuscarPanelLabel;
    public JTextField IDBuscarPaneltextField5;

    public JButton Guardarbutton1;
    public JButton Limpiarbutton2;
    public JButton Borrarbutton3;
    public JButton Buscarbutton4;
    public JButton Reportebutton5;

    public JTable table1;

    private PacienteTableModel tableModel;
    private Border defaultBorder = new JTextField().getBorder();

    public View() {

        PacienteInfo.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Paciente",
                TitledBorder.LEFT, TitledBorder.TOP));

        BuscarPacientePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Búsqueda",
                TitledBorder.LEFT, TitledBorder.TOP));

        TablaPacientesPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Listado",
                TitledBorder.LEFT, TitledBorder.TOP));

        int[] cols = {PacienteTableModel.ID, PacienteTableModel.NOMBRE, PacienteTableModel.FECHANAC, PacienteTableModel.TELEFONO};
        tableModel = new PacienteTableModel(cols, java.util.Collections.emptyList());
        table1.setModel(tableModel);

        Guardarbutton1.addActionListener(e -> {
            if (validarCampos()) {
                controller.agregarPaciente(
                        IDtextField1.getText(),
                        NombretextField2.getText(),
                        FechaNacimientotextField3.getText(),
                        TelefonotextField4.getText()
                );
                limpiarCampos();
            }
        });

        Limpiarbutton2.addActionListener(e -> limpiarCampos());

        Borrarbutton3.addActionListener(e -> {
            String id = IDtextField1.getText();
            if (id.isBlank()) {
                IDtextField1.setBorder(new LineBorder(Color.RED, 2));
            } else {
                IDtextField1.setBorder(defaultBorder);
                controller.eliminarPacientePorID(id);
                limpiarCampos();
            }
        });

        Buscarbutton4.addActionListener(e -> {
            String criterio = IDBuscarPaneltextField5.getText();
            controller.buscarPorNombreOID(criterio);
        });

        Reportebutton5.addActionListener(e -> {
            String id = IDBuscarPaneltextField5.getText();
            controller.generarReporte(id.isBlank() ? null : id);
        });
    }

    private boolean validarCampos() {
        boolean valid = true;

        if (IDtextField1.getText().isBlank()) {
            IDtextField1.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            IDtextField1.setBorder(defaultBorder);
        }

        if (NombretextField2.getText().isBlank()) {
            NombretextField2.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            NombretextField2.setBorder(defaultBorder);
        }

        if (FechaNacimientotextField3.getText().isBlank()) {
            FechaNacimientotextField3.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            FechaNacimientotextField3.setBorder(defaultBorder);
        }

        if (TelefonotextField4.getText().isBlank()) {
            TelefonotextField4.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            TelefonotextField4.setBorder(defaultBorder);
        }

        return valid;
    }

    public void limpiarCampos() {
        if (model != null) {
            model.setActual(new Paciente()); // ← Aquí se asigna un objeto vacío
            model.setPacientes(Service.instance().getPacientes()); // ← Refresca la lista completa
        }
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
        model.addPropertyChangeListener(this);
        refreshTable(model.getPacientes());
        model.addPropertyChangeListener(evt -> {
            if (Model.ACTUAL.equals(evt.getPropertyName())) {
                Paciente me = model.getActual();
                IDtextField1.setText(me.getId());
                NombretextField2.setText(me.getNombre());
                FechaNacimientotextField3.setText(String.valueOf(me.getFechaNacimiento()));
                TelefonotextField4.setText(me.getTelefono());
            }
        });
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (Model.PACIENTES.equals(evt.getPropertyName())) {
            refreshTable((List<Paciente>) evt.getNewValue());
        }
    }

    public void refreshTable(List<Paciente> pacientes) {
        tableModel.setRows(pacientes);
    }

    public void setModelSearchResults(List<Paciente> pacientes) {
        tableModel.setRows(pacientes);
    }

    public Component getPanel() {
        return panel1;
    }
}
