
package recetas.presentation.catalogos.medicos;

import recetas.logic.Medico;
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


    public JPanel panel;
    public JPanel MedicoPanel;
    public JPanel BusquedaPanel;
    public JPanel ListadoPanel;
    public JTextField IDtextField;
    public JTextField EspecialidadtextField2;
    public JTextField NombretextField;
    public JLabel IDLabel;
    public JLabel especialidadLabel;
    public JLabel NombreLabel;
    public JTextField NombreBusquedatextField;
    public JLabel NombreBusquedaLabel;
    public JButton Buscarbutton;
    public JButton Reportebutton;
    public JTable table1;
    public JButton Guardarbutton;
    public JButton Limpiarbutton;
    public JButton Borrarbutton;

    private MedicoTableModel tableModel;
    private Border defaultBorder = new JTextField().getBorder();

    public View() {
        // Configurar bordes
        MedicoPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Médico",
                TitledBorder.LEFT, TitledBorder.TOP));

        BusquedaPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Búsqueda",
                TitledBorder.LEFT, TitledBorder.TOP));

        ListadoPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Listado",
                TitledBorder.LEFT, TitledBorder.TOP));

        // Inicializar tabla
        int[] cols = {MedicoTableModel.ID, MedicoTableModel.NOMBRE, MedicoTableModel.ESPECIALIDAD};
        tableModel = new MedicoTableModel(cols, java.util.Collections.emptyList());
        table1.setModel(tableModel);

        // Guardar médico
        Guardarbutton.addActionListener(e -> {
            if (validarCampos()) {
                controller.agregarMedico(IDtextField.getText(),
                        NombretextField.getText(),
                        EspecialidadtextField2.getText());
                limpiarCampos();
            }
        });

        // Eliminar médico por ID
        Borrarbutton.addActionListener(e -> {
            if (IDtextField.getText().isBlank()) {
                IDtextField.setBorder(new LineBorder(Color.RED, 2));
            } else {
                IDtextField.setBorder(defaultBorder);
                controller.eliminarMedicoPorID(IDtextField.getText());
                limpiarCampos();
            }
        });

        // Buscar por nombre o ID
        Buscarbutton.addActionListener(e -> {
            if (controller != null) {
                String input = NombreBusquedatextField.getText().trim();
                if (!input.isEmpty()) {
                    controller.buscarPorNombreOID(input);
                }
            }
        });

        // Generar reporte
        Reportebutton.addActionListener(e -> {
            if (controller != null) {
                controller.generarReporte();
            }
        });

        // Limpiar campos
        Limpiarbutton.addActionListener(e -> limpiarCampos());
    }

    private boolean validarCampos() {
        boolean valid = true;

        if (IDtextField.getText().isBlank()) {
            IDtextField.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            IDtextField.setBorder(defaultBorder);
        }

        if (NombretextField.getText().isBlank()) {
            NombretextField.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            NombretextField.setBorder(defaultBorder);
        }

        if (EspecialidadtextField2.getText().isBlank()) {
            EspecialidadtextField2.setBorder(new LineBorder(Color.RED, 2));
            valid = false;
        } else {
            EspecialidadtextField2.setBorder(defaultBorder);
        }

        return valid;
    }

    public void limpiarCampos() {
        if (model != null) {
            model.setActual(new Medico());
            model.setMedicosFiltrados(Service.instance().getMedicos());
        }
    }

    public void setController(Controller c) {
        this.controller = c;
    }

    public void setModel(Model m) {
        this.model = m;
        m.addPropertyChangeListener(this);
        refreshTable(model.getMedicos());
        model.addPropertyChangeListener(evt -> {
            if (Model.ACTUAL.equals(evt.getPropertyName())) {
                Medico me = model.getActual();
                IDtextField.setText(me.getId());
                NombretextField.setText(me.getNombre());
                EspecialidadtextField2.setText(me.getEspecialidad());
            }
        });

    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (Model.MEDICOS.equals(evt.getPropertyName())) {
            refreshTable((List<Medico>) evt.getNewValue());
        }
    }

    private void refreshTable(List<Medico> medicos) {
        tableModel.setRows(medicos);
    }

    public JPanel getPanel() {
        return panel;
    }
}
