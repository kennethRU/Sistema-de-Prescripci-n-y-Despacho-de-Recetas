package recetas.presentation.catalogos.medicos;

import recetas.logic.Medico;
import recetas.logic.Service;

import javax.swing.*;
import java.util.List;

public class Controller {
    private final Model model;
    private final View view;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public void agregarMedico(String id, String nombre, String especialidad) {
        try {
            Medico m = new Medico(id, nombre, especialidad);
            Service.instance().saveMedico(m);
            Service.instance().store();
            model.loadMedicos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al agregar médico", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }


    public void eliminarMedico(Medico m) {
        try {
            Service.instance().deleteMedico(m.getId());
            model.loadMedicos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al eliminar médico", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }


    public void eliminarMedicoPorID(String id) {
        try {
            Medico m = Service.instance().getMedicos().stream()
                    .filter(med -> med.getId().equals(id))
                    .findFirst()
                    .orElse(null);

            if (m != null) {
                Service.instance().deleteMedico(id);
                Service.instance().store();
                model.loadMedicos();
            } else {
                JOptionPane.showMessageDialog(view, "No se encontró un médico con ese ID.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al eliminar médico", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }


    public void buscarPorNombreOID(String input) {
        try {
            String texto = input.toLowerCase().trim();
            List<Medico> resultado = Service.instance().getMedicos().stream()
                    .filter(m -> m.getId().toLowerCase().contains(texto) ||
                            m.getNombre().toLowerCase().contains(texto))
                    .toList();

            model.setMedicosFiltrados(resultado);

            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(view, "No se encontraron médicos con ese criterio.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error en la búsqueda", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }


    public void generarReporte() {
        try {
            List<Medico> medicos = model.getMedicos();
            StringBuilder reporte = new StringBuilder("Reporte de Médicos:\n\n");
            for (Medico m : medicos) {
                reporte.append(String.format("ID: %s, Nombre: %s, Especialidad: %s\n",
                        m.getId(), m.getNombre(), m.getEspecialidad()));
            }
            JOptionPane.showMessageDialog(view, reporte.toString(), "Reporte", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al generar reporte", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
