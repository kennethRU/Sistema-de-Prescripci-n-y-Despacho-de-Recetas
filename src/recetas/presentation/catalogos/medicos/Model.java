//package recetas.presentation.catalogos.medicos;
//
//import recetas.logic.Medico;
//import recetas.logic.Service;
//
//import java.beans.PropertyChangeListener;
//import java.beans.PropertyChangeSupport;
//import java.util.List;
//
//public class Model {
//    public static final String MEDICOS = "medicos";
//
//    private List<Medico> medicos;             // Lista completa de médicos
//    private List<Medico> medicosFiltrados;    // Lista filtrada según búsqueda
//    private final PropertyChangeSupport support;
//
//    public Model() {
//        support = new PropertyChangeSupport(this);
//        loadMedicos(); // Carga inicial de la lista
//    }
//
//    public void addPropertyChangeListener(PropertyChangeListener listener) {
//        support.addPropertyChangeListener(listener);
//    }
//
//    /**
//     * Carga todos los médicos desde el Service
//     * y notifica a los listeners que la lista cambió.
//     */
//    public void loadMedicos() {
//        this.medicos = Service.instance().getMedicos();
//        medicosFiltrados = null;
//        support.firePropertyChange(MEDICOS, null, medicos);
//    }
//
//    /**
//     * Devuelve la lista actual que debe mostrar el View:
//     * si hay filtrados, retorna esa lista, sino la lista completa.
//     */
//    public List<Medico> getMedicos() {
//        return medicosFiltrados != null ? medicosFiltrados : medicos;
//    }
//
//    /**
//     * Establece la lista filtrada y notifica a los listeners
//     */
//    public void setMedicosFiltrados(List<Medico> filtrados) {
//        this.medicosFiltrados = filtrados;
//        support.firePropertyChange(MEDICOS, null, filtrados);
//    }
//
//    /**
//     * Devuelve la lista completa de médicos sin filtro
//     */
//    public List<Medico> getMedicosCompletos() {
//        return medicos;
//    }
//}
package recetas.presentation.catalogos.medicos;

import recetas.logic.Medico;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.List;

public class Model {
    public static final String MEDICOS = "medicos";

    private List<Medico> medicos;
    private List<Medico> medicosFiltrados;
    private final PropertyChangeSupport support;
    public static final String ACTUAL = "actual";

    private Medico actual;

    public Medico getActual() {
        return actual;
    }

    public void setActual(Medico nuevoActual) {
        Medico viejo = this.actual;
        this.actual = nuevoActual;
        support.firePropertyChange(ACTUAL, viejo, nuevoActual);
    }

    public Model() {
        support = new PropertyChangeSupport(this);
        loadMedicos();
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }


    public void loadMedicos() {
        this.medicos = Service.instance().getMedicos();
        medicosFiltrados = null;
        support.firePropertyChange(MEDICOS, null, medicos);
    }


    public List<Medico> getMedicos() {
        return medicosFiltrados != null ? medicosFiltrados : medicos;
    }


    public void setMedicosFiltrados(List<Medico> filtrados) {
        this.medicosFiltrados = filtrados;
        support.firePropertyChange(MEDICOS, null, filtrados);
    }


    public List<Medico> getMedicosCompletos() {
        return medicos;
    }
}
