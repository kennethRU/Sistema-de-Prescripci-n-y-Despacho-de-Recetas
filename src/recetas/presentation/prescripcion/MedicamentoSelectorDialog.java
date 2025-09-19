package recetas.presentation.prescripcion;

import recetas.logic.Medicamento;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MedicamentoSelectorDialog extends JDialog {
    private JPanel panel;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JLabel filtrarLabel;
    private JComboBox<String> filtrarBox;
    private JTextField filtrarTxt;
    private JTable medicamentosTable;
    private JScrollPane scrollPane;

    private DefaultTableModel modeloTabla;
    private Medicamento medicamentoSeleccionado;

    public MedicamentoSelectorDialog(Window owner, List<Medicamento> medicamentosIniciales, Controller controller) {
        super(owner, "Prescribir - Agregar Medicamento", ModalityType.APPLICATION_MODAL);
        setContentPane(panel);
        setModal(true);
        setSize(500, 300);
        setLocationRelativeTo(owner);
        getRootPane().setDefaultButton(buttonOK);

        filtrarBox.setModel(new DefaultComboBoxModel<>(new String[]{"nombre", "codigo"}));

        modeloTabla = new DefaultTableModel(new String[]{"Código", "Nombre", "Presentación"}, 0);
        medicamentosTable.setModel(modeloTabla);

        cargarMedicamentos(medicamentosIniciales);

        buttonOK.addActionListener(e -> {
            int fila = medicamentosTable.getSelectedRow();
            if (fila >= 0) {
                String codigo = modeloTabla.getValueAt(fila, 0).toString();
                List<Medicamento> resultado = controller.buscarMedicamentos(codigo);
                if (!resultado.isEmpty()) {
                    medicamentoSeleccionado = resultado.get(0);
                }
            }
            dispose();
        });

        buttonCancel.addActionListener(e -> {
            medicamentoSeleccionado = null;
            dispose();
        });

        filtrarTxt.addActionListener(e -> buscar(controller));
        filtrarBox.addActionListener(e -> buscar(controller));

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        panel.registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void buscar(Controller controller) {
        String criterio = filtrarTxt.getText().trim();
        String tipoFiltro = filtrarBox.getSelectedItem().toString();

        if (!criterio.isEmpty()) {
            List<Medicamento> resultados = controller.buscarMedicamentos(criterio); // Puedes adaptar para usar tipoFiltro
            cargarMedicamentos(resultados);
        }
    }

    private void cargarMedicamentos(List<Medicamento> medicamentos) {
        modeloTabla.setRowCount(0);
        for (Medicamento m : medicamentos) {
            modeloTabla.addRow(new Object[]{
                    m.getCodigo(), m.getNombre(), m.getPresentacion()
            });
        }
    }

    public Medicamento getMedicamentoSeleccionado() {
        return medicamentoSeleccionado;
    }
}