package recetas.presentation.despacho;

import recetas.logic.Receta;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class Model {
    public static final String RECETAS = "recetas";

    private List<Receta> recetasElegibles;
    private final PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        cargarRecetasElegibles(LocalDate.now());
    }

    public void cargarRecetasElegibles(LocalDate hoy) {
        List<Receta> todas = Service.instance().getRecetas();
        List<Receta> filtradas = todas.stream()
                .filter(r -> r.getEstado().equals("confeccionada") || r.getEstado().equals("lista"))
                .filter(r -> {
                    LocalDate retiro = r.getFechaRetiro();
                    if (retiro == null) return true;
                    return !retiro.isBefore(hoy.minusDays(30)) && !retiro.isAfter(hoy.plusDays(30));
                })
                .collect(Collectors.toList());

        setRecetasElegibles(filtradas);
    }

    public void cambiarEstado(Receta receta, String nuevoEstado) {
        receta.setEstado(nuevoEstado);
        try {
            Service.instance().saveReceta(receta);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔁 Refiltrar recetas elegibles después del cambio
        cargarRecetasElegibles(LocalDate.now());
    }

    public List<Receta> getRecetasElegibles() {
        return recetasElegibles;
    }

    public void setRecetasElegibles(List<Receta> nuevas) {
        List<Receta> anteriores = this.recetasElegibles;
        this.recetasElegibles = nuevas;
        support.firePropertyChange(RECETAS, anteriores, nuevas);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
}
