package recetas.presentation.catalogos.medicamentos;

import recetas.logic.Medicamento;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

public class Model {
    public static final String MEDICAMENTOS = "medicamentos";
    public static final String ACTUAL = "actual";

    private Medicamento actual;
    private List<Medicamento> medicamentos;
    private final PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        medicamentos = new ArrayList<>();
        loadMedicamentos();
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
    public Medicamento getActual() {
        return actual;
    }

    public void setActual(Medicamento nuevoActual) {
        Medicamento viejo = this.actual;
        this.actual = nuevoActual;
        support.firePropertyChange(ACTUAL, viejo, nuevoActual);
    }


    public void loadMedicamentos() {
        List<Medicamento> oldList = new ArrayList<>(medicamentos);
        medicamentos = Service.instance().getMedicamentos();
        support.firePropertyChange(MEDICAMENTOS, oldList, medicamentos);
    }

    public void setMedicamentos(List<Medicamento> nuevosMedicamentos) {
        List<Medicamento> oldList = new ArrayList<>(medicamentos);
        medicamentos = nuevosMedicamentos;
        support.firePropertyChange(MEDICAMENTOS, oldList, nuevosMedicamentos);
    }

    public List<Medicamento> getMedicamentos() {
        return new ArrayList<>(medicamentos);
    }
}
