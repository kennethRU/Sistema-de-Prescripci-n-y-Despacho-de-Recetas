package recetas.presentation.historico;

import recetas.logic.Receta;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.List;

public class Model {
    public static final String RECETAS = "recetas";

    private List<Receta> recetas;
    private PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        recetas = List.of();

        // 🔔 Suscribirse al Service para escuchar cambios globales en recetas
        Service.instance().addPropertyChangeListener(evt -> {
            if ("recetas".equals(evt.getPropertyName())) {
                setRecetas(Service.instance().getRecetas());
            }
        });
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void setRecetas(List<Receta> nuevasRecetas) {
        this.recetas = nuevasRecetas;
        support.firePropertyChange(RECETAS, null, recetas);
    }

    public List<Receta> getRecetas() {
        return recetas;
    }
}
