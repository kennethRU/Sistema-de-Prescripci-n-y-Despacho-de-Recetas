package recetas.presentation.prescripcion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MedicamentoDetallesDialog extends JDialog {
    private JPanel panel;
    private JLabel cantidadLabel;
    private JLabel duracionLabel;
    private JLabel indicacionesLabel;
    private JSpinner cantidadSpinner;
    private JSpinner duracionSpinner;
    private JTextField indicacionesField;
    private JButton buttonOK;
    private JButton buttonCancel;

    private int cantidad;
    private int duracion;
    private String indicaciones;
    private boolean confirmado = false;

    public MedicamentoDetallesDialog(Window owner, String nombreMedicamento) {
        super(owner, "Editar Línea - " + nombreMedicamento, ModalityType.APPLICATION_MODAL);
        setContentPane(panel);
        setModal(true);
        setSize(600, 350);
        setLocationRelativeTo(owner);
        getRootPane().setDefaultButton(buttonOK);

        indicacionesLabel.setText("Indicaciones para: " + nombreMedicamento);

        if (cantidadSpinner.getModel() == null) {
            cantidadSpinner.setModel(new SpinnerNumberModel(1, 1, 1000, 1));
        }
        if (duracionSpinner.getModel() == null) {
            duracionSpinner.setModel(new SpinnerNumberModel(1, 1, 365, 1));
        }

        buttonOK.addActionListener(e -> {
            cantidad = (Integer) cantidadSpinner.getValue();
            duracion = (Integer) duracionSpinner.getValue();
            indicaciones = indicacionesField.getText().trim();
            confirmado = true;
            dispose();
        });

        buttonCancel.addActionListener(e -> {
            confirmado = false;
            dispose();
        });

        // Cierre por ventana o ESC
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        panel.registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void setCantidad(int cantidad) {
        cantidadSpinner.setValue(cantidad);
    }

    public void setDuracion(int duracion) {
        duracionSpinner.setValue(duracion);
    }

    public void setIndicaciones(String indicaciones) {
        indicacionesField.setText(indicaciones);
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getDuracion() {
        return duracion;
    }

    public String getIndicaciones() {
        return indicaciones;
    }
}