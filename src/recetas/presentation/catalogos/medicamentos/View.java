package recetas.presentation.catalogos.medicamentos;

import recetas.logic.Medicamento;
import recetas.logic.Service;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class View extends JPanel {

    private Controller controller;
    private Model model;

    private JPanel panel;

    private JLabel CodigoLabel;
    private JLabel NombreLabel;
    private JLabel PresentacionLabel;
    private JLabel BusquedaLabel;

    private JTextField CodigotextField1;
    private JTextField NombretextField2;
    private JTextField PresentaciontextField3;
    private JTextField CodigoBusquedatextField4;

    private JButton Guardarbutton1;
    private JButton limpiarButton;
    private JButton borrarButton;
    private JButton buscarButton;
    private JButton reporteButton;

    private JTable table1;
    private JPanel Medicamento;
    private JPanel Buscar;
    private JPanel Listado;
    private DefaultTableModel tableModel;

    public View() {

        Medicamento.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Medicamento",
                TitledBorder.LEFT, TitledBorder.TOP));

        Buscar.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Búsqueda",
                TitledBorder.LEFT, TitledBorder.TOP));

        Listado.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Listado",
                TitledBorder.LEFT, TitledBorder.TOP));


        tableModel = new DefaultTableModel(new Object[]{"Codigo", "Nombre", "Presentacion"}, 0);
        table1.setModel(tableModel);

        Guardarbutton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validarCampos()) { // Solo se agrega si todos los campos están llenos
                    if (controller != null) {
                        controller.agregarMedicamento(
                                CodigotextField1.getText(),
                                NombretextField2.getText(),
                                PresentaciontextField3.getText()
                        );
                    }
                }
            }
        });


        borrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Reiniciar color
                CodigotextField1.setBackground(Color.WHITE);

                if (CodigotextField1.getText().trim().isEmpty()) {
                    // Solo marcar en rojo si está vacío
                    CodigotextField1.setBackground(Color.PINK);
                } else {
                    // Si tiene contenido, llamar al controller y limpiar color
                    if (controller != null) {
                        controller.eliminarMedicamento(CodigotextField1.getText());
                    }
                    CodigotextField1.setBackground(Color.WHITE);
                }
            }
        });


        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });

        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) {
                    controller.buscarMedicamentos(CodigoBusquedatextField4.getText());
                }
            }
        });

        reporteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) {
                    controller.generarReporte(CodigoBusquedatextField4.getText());
                }
            }
        });
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
        refrescarTabla(model.getMedicamentos());
        model.addPropertyChangeListener(evt -> {
            if (Model.ACTUAL.equals(evt.getPropertyName())) {
                Medicamento m = model.getActual();
                CodigotextField1.setText(m.getCodigo());
                NombretextField2.setText(m.getNombre());
                PresentaciontextField3.setText(m.getPresentacion());
            }
        });

    }

    public JPanel getPanel() {
        return panel;
    }

    public void refrescarTabla(List<Medicamento> lista) {
        tableModel.setRowCount(0);
        for (Medicamento m : lista) {
            tableModel.addRow(new Object[]{m.getCodigo(), m.getNombre(), m.getPresentacion()});
        }
    }

    public void limpiarCampos() {
        if (model != null) {
            model.setActual(new Medicamento());
            model.setMedicamentos(Service.instance().getMedicamentos());
        }
    }


    private boolean validarCampos() {
        boolean todoCorrecto = true;

        CodigotextField1.setBackground(Color.WHITE);
        NombretextField2.setBackground(Color.WHITE);
        PresentaciontextField3.setBackground(Color.WHITE);

        if (CodigotextField1.getText().trim().isEmpty()) {
            CodigotextField1.setBackground(Color.PINK); // rojo claro
            todoCorrecto = false;
        }
        if (NombretextField2.getText().trim().isEmpty()) {
            NombretextField2.setBackground(Color.PINK);
            todoCorrecto = false;
        }
        if (PresentaciontextField3.getText().trim().isEmpty()) {
            PresentaciontextField3.setBackground(Color.PINK);
            todoCorrecto = false;
        }

        return todoCorrecto;
    }

}
