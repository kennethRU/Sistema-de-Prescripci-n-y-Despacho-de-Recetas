package recetas.presentation.prescripcion;

import recetas.logic.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class PacienteSelectorDialog extends JDialog {
    private JPanel panel;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JPanel panelPacientes;
    private JLabel filtratLabel;
    private JComboBox<String> boxFiltrar;
    private JTextField filtrarTxt;
    private JTable tablaPacientes;

    private DefaultTableModel modeloTabla;
    private Paciente pacienteSeleccionado;

    public PacienteSelectorDialog(Window owner, List<Paciente> pacientesIniciales, Controller controller) {
        super(owner, "Prescribir - Buscar Paciente", ModalityType.APPLICATION_MODAL);
        setSize(500, 300);
        setLocationRelativeTo(owner);

        panel = new JPanel(new BorderLayout(10, 10));
        setContentPane(panel);

        // Filtro
        JPanel filtroPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtratLabel = new JLabel("Filtrar por:");
        boxFiltrar = new JComboBox<>(new String[]{"id", "nombre"});
        filtrarTxt = new JTextField(20);
        filtroPanel.add(filtratLabel);
        filtroPanel.add(boxFiltrar);
        filtroPanel.add(filtrarTxt);

        // Tabla
        modeloTabla = new DefaultTableModel(new String[]{"Id", "Nombre", "Teléfono", "Fec. Nac."}, 0);
        tablaPacientes = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaPacientes);

        panelPacientes = new JPanel(new BorderLayout());
        panelPacientes.add(scrollTabla, BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonOK = new JButton("OK");
        buttonCancel = new JButton("Cancelar");
        botonesPanel.add(buttonOK);
        botonesPanel.add(buttonCancel);

        panel.add(filtroPanel, BorderLayout.NORTH);
        panel.add(panelPacientes, BorderLayout.CENTER);
        panel.add(botonesPanel, BorderLayout.SOUTH);

        buttonOK.addActionListener(e -> {
            int fila = tablaPacientes.getSelectedRow();
            if (fila >= 0) {
                String id = modeloTabla.getValueAt(fila, 0).toString();
                List<Paciente> resultado = controller.buscarPacientes(id);
                if (!resultado.isEmpty()) {
                    pacienteSeleccionado = resultado.get(0);
                }
            }
            dispose();
        });

        buttonCancel.addActionListener(e -> {
            pacienteSeleccionado = null;
            dispose();
        });

        filtrarTxt.addActionListener(e -> buscar(controller));
        boxFiltrar.addActionListener(e -> buscar(controller));

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        panel.registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);

        cargarPacientes(pacientesIniciales);
    }

    private void buscar(Controller controller) {
        String criterio = filtrarTxt.getText().trim();
        String tipoFiltro = boxFiltrar.getSelectedItem().toString();

        if (!criterio.isEmpty()) {
            List<Paciente> resultados = controller.buscarPacientes(criterio); // Puedes adaptar para usar tipoFiltro
            cargarPacientes(resultados);
        }
    }

    private void cargarPacientes(List<Paciente> pacientes) {
        modeloTabla.setRowCount(0);
        for (Paciente p : pacientes) {
            modeloTabla.addRow(new Object[]{
                    p.getId(), p.getNombre(), p.getTelefono(), p.getFechaNacimiento()
            });
        }
    }

    public Paciente getPacienteSeleccionado() {
        return pacienteSeleccionado;
    }
}