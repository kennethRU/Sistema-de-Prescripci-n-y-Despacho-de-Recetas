package recetas.presentation.prescripcion;

import recetas.logic.*;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {
    private Model model;
    private View view;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public List<Paciente> buscarPacientes(String filtro) {
        return Service.instance().getPacientes().stream()
                .filter(p -> p.getId().toLowerCase().contains(filtro.toLowerCase())
                        || p.getNombre().toLowerCase().contains(filtro.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Medicamento> buscarMedicamentos(String filtro) {
        return Service.instance().getMedicamentos().stream()
                .filter(m -> m.getCodigo().toLowerCase().contains(filtro.toLowerCase())
                        || m.getNombre().toLowerCase().contains(filtro.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void seleccionarPaciente(Paciente p) {
        model.nuevaReceta(p);
    }

    public void agregarMedicamento(Medicamento med, int cant, String indic, int duracion) {
        MedicamentoPrescrito mp = new MedicamentoPrescrito(med, cant, indic, duracion);
        model.agregarMedicamento(mp);
    }

    public void eliminarMedicamento(int index) {
        model.eliminarMedicamento(index);
    }

    public void actualizarMedicamento(int index, Medicamento med, int cant, String indic, int duracion) {
        MedicamentoPrescrito mp = new MedicamentoPrescrito(med, cant, indic, duracion);
        model.actualizarMedicamento(index, mp);
    }

    public void guardarReceta() {
        try {
            Service.instance().saveReceta(model.getReceta());
            Service.instance().store();
            JOptionPane.showMessageDialog(view.getPanel(), "Receta guardada con éxito");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view.getPanel(), "Error: " + e.getMessage());
        }
    }
}