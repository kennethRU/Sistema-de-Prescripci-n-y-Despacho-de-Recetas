package recetas.presentation.historico;

import recetas.logic.Receta;
import recetas.logic.MedicamentoPrescrito;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class DetallesDialog extends JDialog {
    private JPanel contentPane;
    private JButton buttonCancel;
    private JPanel panel;
    private JPanel panelbajo;
    private JLabel IdLabel;
    private JLabel pacienteLabel;
    private JLabel retiroLabel;
    private JLabel estadoLabel;
    private JLabel medicamentosLabel;
    private JTable tablaMedicamentos;

    public DetallesDialog(JFrame parent, Receta receta) {
        super(parent, "Detalles de Receta", true);
        setContentPane(contentPane);
        setModal(true);
        setSize(500, 400);
        setLocationRelativeTo(parent);


        IdLabel.setText("ID: " + receta.getId());
        pacienteLabel.setText("Paciente: " + receta.getPaciente().getNombre());
        retiroLabel.setText("Fecha de retiro: " + receta.getFechaRetiro());
        estadoLabel.setText("Estado: " + receta.getEstado());

        String[] columnas = {"Medicamento", "Presentación", "Cantidad"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);
        for (MedicamentoPrescrito mp : receta.getMedicamentos()) {
            model.addRow(new Object[]{
                    mp.getMedicamento().getNombre(),
                    mp.getMedicamento().getPresentacion(),
                    mp.getCantidad()
            });
        }
        tablaMedicamentos.setModel(model);

       buttonCancel.addActionListener(e -> dispose());

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        contentPane.registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }
}