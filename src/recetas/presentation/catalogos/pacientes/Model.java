package recetas.presentation.catalogos.pacientes;

import recetas.logic.Medicamento;
import recetas.logic.Paciente;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Model {

    public static final String PACIENTES = "pacientes";

    private List<Paciente> pacientes;
    private final PropertyChangeSupport support;
    public static final String ACTUAL = "actual";

    private Paciente actual;

    public Paciente getActual() {
        return actual;
    }
    public void setPacientes(List<Paciente> nuevosPacientes) {
        List<Paciente> oldList = new ArrayList<>(pacientes);
        pacientes = nuevosPacientes;
        support.firePropertyChange(PACIENTES, oldList, nuevosPacientes);
    }
    public void setActual(Paciente nuevoActual) {
        Paciente viejo = this.actual;
        this.actual = nuevoActual;
        support.firePropertyChange(ACTUAL, viejo, nuevoActual);
    }
    public Model() {
        support = new PropertyChangeSupport(this);
        loadPacientes();
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void loadPacientes() {
        this.pacientes = Service.instance().getPacientes();
        support.firePropertyChange(PACIENTES, null, pacientes);
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public void eliminarPacientePorID(String id) throws Exception {
        Service.instance().deletePaciente(id);
        loadPacientes();
    }

    public List<Paciente> buscarPorID(String id) {
        if (id == null || id.isBlank()) return pacientes;
        return pacientes.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .collect(Collectors.toList());
    }
}
