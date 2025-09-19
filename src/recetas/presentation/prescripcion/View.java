package recetas.presentation.prescripcion;

import com.github.lgooddatepicker.components.DatePicker;
import recetas.logic.Medicamento;
import recetas.logic.MedicamentoPrescrito;
import recetas.logic.Paciente;
import recetas.logic.Receta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class View {
    public JPanel panel;
    public JPanel panelControl;
    public JPanel panelMedicamento;
    public JPanel panelPaciente;
    public JPanel panelReceta;
    public JPanel panelAjustar;

    public JButton buscarPacienteButton;
    public JButton PacienteBtn;
    public DatePicker elegirFecha;
    public JTable tablaMed;
    public JButton guardarBtn;
    public JButton limpiarBtn;
    public JButton descartarBtn;
    public JButton detallesBtn;

    private JLabel retiroLabel;
    private JLabel pacienteLabel;

    private Controller controller;
    private Model model;
    private DefaultTableModel tmMedicamentos;

    public View() {
        initComponents();
    }

    private void initComponents() {
        panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelControl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelControl.setBorder(BorderFactory.createTitledBorder("Control"));
        panelControl.add(buscarPacienteButton);
        panelControl.add(PacienteBtn);

        tmMedicamentos = new DefaultTableModel(new String[]{
                "Medicamento", "Presentación", "Cantidad", "Indicaciones", "Duración"
        }, 0);
        tablaMed.setModel(tmMedicamentos);
        JScrollPane scrollTabla = new JScrollPane(tablaMed);

        panelReceta = new JPanel(new BorderLayout(5, 5));
        panelReceta.setBorder(BorderFactory.createTitledBorder("Receta Médica"));

        retiroLabel = new JLabel("Fecha de retiro:");
        pacienteLabel = new JLabel("Paciente: ");

        JPanel fechaPanel = new JPanel();
        fechaPanel.setLayout(new BoxLayout(fechaPanel, BoxLayout.Y_AXIS));

        JPanel filaFecha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaFecha.add(retiroLabel);
        filaFecha.add(elegirFecha);

        JPanel filaPaciente = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaPaciente.add(pacienteLabel);

        fechaPanel.add(filaFecha);
        fechaPanel.add(filaPaciente);

        panelReceta.add(fechaPanel, BorderLayout.NORTH);
        panelReceta.add(scrollTabla, BorderLayout.CENTER);

        panelAjustar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAjustar.setBorder(BorderFactory.createTitledBorder("Ajustar Prescripción"));
        panelAjustar.add(guardarBtn);
        panelAjustar.add(limpiarBtn);
        panelAjustar.add(descartarBtn);
        panelAjustar.add(detallesBtn);

        JPanel secciones = new JPanel();
        secciones.setLayout(new BoxLayout(secciones, BoxLayout.Y_AXIS));
        secciones.add(panelControl);
        secciones.add(panelReceta);
        secciones.add(panelAjustar);

        panel.add(secciones, BorderLayout.CENTER);

        buscarPacienteButton.addActionListener(e -> {
            PacienteSelectorDialog dialog = new PacienteSelectorDialog(
                    SwingUtilities.getWindowAncestor(panel), controller.buscarPacientes(""), controller
            );
            dialog.setVisible(true);
            Paciente seleccionado = dialog.getPacienteSeleccionado();
            if (seleccionado != null) {
                controller.seleccionarPaciente(seleccionado);
                pacienteLabel.setText("Paciente: " + seleccionado.getNombre());
                JOptionPane.showMessageDialog(panel, "Paciente seleccionado: " + seleccionado.getNombre());
            }
        });

        PacienteBtn.addActionListener(e -> {
            MedicamentoSelectorDialog selector = new MedicamentoSelectorDialog(
                    SwingUtilities.getWindowAncestor(panel), controller.buscarMedicamentos(""), controller
            );
            selector.setVisible(true);
            Medicamento seleccionado = selector.getMedicamentoSeleccionado();

            if (seleccionado != null) {
                MedicamentoDetallesDialog detalles = new MedicamentoDetallesDialog(
                        SwingUtilities.getWindowAncestor(panel),
                        seleccionado.getNombre()
                );
                detalles.setVisible(true);

                if (detalles.isConfirmado()) {
                    controller.agregarMedicamento(
                            seleccionado,
                            detalles.getCantidad(),
                            detalles.getIndicaciones(),
                            detalles.getDuracion()
                    );
                    RecetaToTable();
                }
            }
        });

        guardarBtn.addActionListener(e -> {
            if (!validarCamposReceta()) return;

            if (model.getReceta() != null) {
                model.getReceta().setFechaRetiro(elegirFecha.getDate());
            }
            controller.guardarReceta();
        });

        limpiarBtn.addActionListener(e -> {
            elegirFecha.clear();
            tablaMed.clearSelection();
            pacienteLabel.setText("Paciente: ");
            model.setReceta(new Receta());
        });

        descartarBtn.addActionListener(e -> {
            int row = tablaMed.getSelectedRow();
            if (row >= 0) {
                controller.eliminarMedicamento(row);
                RecetaToTable();
            }
        });

        detallesBtn.addActionListener(e -> {
            int row = tablaMed.getSelectedRow();
            if (row >= 0) {
                MedicamentoPrescrito mp = model.getReceta().getMedicamentos().get(row);

                MedicamentoDetallesDialog dialog = new MedicamentoDetallesDialog(
                        SwingUtilities.getWindowAncestor(panel),
                        mp.getMedicamento().getNombre()
                );

                dialog.setCantidad(mp.getCantidad());
                dialog.setDuracion(mp.getDuracionDias());
                dialog.setIndicaciones(mp.getIndicaciones());

                dialog.setVisible(true);

                if (dialog.isConfirmado()) {
                    mp.setCantidad(dialog.getCantidad());
                    mp.setDuracionDias(dialog.getDuracion());
                    mp.setIndicaciones(dialog.getIndicaciones());
                    RecetaToTable();
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Selecciona un medicamento para editar.");
            }
        });
    }

    private boolean validarCamposReceta() {
        if (elegirFecha.getDate() == null) {
            JOptionPane.showMessageDialog(panel, "Debe seleccionar una fecha de retiro.");
            return false;
        }

        if (model.getReceta() == null || model.getReceta().getPaciente() == null) {
            JOptionPane.showMessageDialog(panel, "Debe seleccionar un paciente.");
            return false;
        }

        if (model.getReceta().getMedicamentos().isEmpty()) {
            JOptionPane.showMessageDialog(panel, "Debe agregar al menos un medicamento.");
            return false;
        }

        for (MedicamentoPrescrito mp : model.getReceta().getMedicamentos()) {
            if (mp.getCantidad() <= 0 ||
                    mp.getIndicaciones() == null || mp.getIndicaciones().isBlank() ||
                    mp.getDuracionDias() <= 0) {
                JOptionPane.showMessageDialog(panel, "Todos los medicamentos deben tener cantidad, duración y una indicación.");
                return false;
            }
        }

        return true;
    }

    public void setController(Controller c) {
        this.controller = c;
    }

    public void setModel(Model m) {
        this.model = m;
        m.addPropertyChangeListener(evt -> {
            if (Model.RECETA.equals(evt.getPropertyName())) {
                RecetaToTable();
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }

    private void RecetaToTable() {
        tmMedicamentos.setRowCount(0);
        if (model.getReceta() != null) {
            for (MedicamentoPrescrito mp : model.getReceta().getMedicamentos()) {
                tmMedicamentos.addRow(new Object[]{
                        mp.getMedicamento().getNombre(),
                        mp.getMedicamento().getPresentacion(),
                        mp.getCantidad(),
                        mp.getIndicaciones(),
                        mp.getDuracionDias() + " días"
                });
            }
        }
    }
}