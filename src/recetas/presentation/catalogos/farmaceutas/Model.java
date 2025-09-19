package recetas.presentation.catalogos.farmaceutas;

import recetas.logic.Farmaceuta;
import recetas.logic.Medico;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.List;

public class Model {
    public static final String FARMACEUTAS = "farmaceutas";

    private List<Farmaceuta> farmaceutas;
    private List<Farmaceuta> farmaFiltrados;    // Lista filtrada según búsqueda
    private final PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        loadFarmaceutas();
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
    public void setFarmaFiltrados(List<Farmaceuta> filtrados) {
        this.farmaFiltrados = filtrados;
        support.firePropertyChange(FARMACEUTAS, null, filtrados);
    }
    public List<Farmaceuta> getFarma() {
        return farmaFiltrados != null ? farmaFiltrados : farmaceutas;
    }

    public void setMedicosFiltrados(List<Farmaceuta> filtrados) {
        this.farmaFiltrados = filtrados;
            support.firePropertyChange(FARMACEUTAS, null, filtrados);
    }
    public void loadFarmaceutas() {
        this.farmaceutas = Service.instance().getFarmaceutas();
        support.firePropertyChange(FARMACEUTAS, null, farmaceutas);
    }

    public List<Farmaceuta> getFarmaceutas() {
        return farmaceutas;
    }
}
