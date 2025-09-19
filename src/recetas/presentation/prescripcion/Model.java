package recetas.presentation.prescripcion;

import recetas.logic.MedicamentoPrescrito;
import recetas.logic.Paciente;
import recetas.logic.Receta;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.time.LocalDate;

public class Model {
    public static final String RECETA = "receta";

    private Receta receta;
    private final PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        receta = null;
    }

    public void nuevaReceta(Paciente paciente) {
        Receta nueva = new Receta(
                "R" + System.currentTimeMillis(),
                LocalDate.now(),
                LocalDate.now().plusDays(3),
                "confeccionada",
                paciente
        );
        setReceta(nueva);
    }

    public void agregarMedicamento(MedicamentoPrescrito mp) {
        if (receta != null) {
            receta.getMedicamentos().add(mp);
            support.firePropertyChange(RECETA, null, receta);
        }
    }

    public void eliminarMedicamento(int index) {
        if (receta != null && index >= 0 && index < receta.getMedicamentos().size()) {
            receta.getMedicamentos().remove(index);
            support.firePropertyChange(RECETA, null, receta);
        }
    }

    public void actualizarMedicamento(int index, MedicamentoPrescrito mp) {
        if (receta != null && index >= 0 && index < receta.getMedicamentos().size()) {
            receta.getMedicamentos().set(index, mp);
            support.firePropertyChange(RECETA, null, receta);
        }
    }

    public void setReceta(Receta nueva) {
        Receta anterior = this.receta;
        this.receta = nueva;
        support.firePropertyChange(RECETA, anterior, nueva);
    }

    public Receta getReceta() {
        return receta;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
}