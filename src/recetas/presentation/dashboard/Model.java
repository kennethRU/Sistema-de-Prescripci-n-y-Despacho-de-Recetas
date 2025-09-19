package recetas.presentation.dashboard;

import recetas.logic.MedicamentoPrescrito;
import recetas.logic.Receta;
import recetas.logic.Service;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

public class Model {
    public static final String USUARIO = "usuario";
    public static final String GRAFICAS = "graficas";

    private recetas.logic.Usuario usuario;
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void setUsuario(recetas.logic.Usuario usuario) {
        recetas.logic.Usuario old = this.usuario;
        this.usuario = usuario;
        support.firePropertyChange(USUARIO, old, usuario);
    }

    public recetas.logic.Usuario getUsuario() {
        return usuario;
    }

    public Map<String, Map<Month, Integer>> getComparativoFiltrado(Date desde, Date hasta) {
        Map<String, Map<Month, Integer>> resultado = new HashMap<>();

        for (Receta r : Service.instance().getRecetas()) {
            Date fecha = java.sql.Date.valueOf(r.getFechaConfeccion());
            if (fecha.before(desde) || fecha.after(hasta)) continue;

            Month mes = r.getFechaConfeccion().getMonth();
            for (MedicamentoPrescrito mp : r.getMedicamentos()) {
                String nombre = mp.getMedicamento().getNombre();
                resultado.putIfAbsent(nombre, new HashMap<>());
                Map<Month, Integer> porMes = resultado.get(nombre);
                porMes.put(mes, porMes.getOrDefault(mes, 0) + mp.getCantidad());
            }
        }

        return resultado;
    }

    public Map<String, Long> getRecetasPorEstado(String medicamento, Date desde, Date hasta) {
        return Service.instance().getRecetas().stream()
                .filter(r -> {
                    Date fecha = java.sql.Date.valueOf(r.getFechaConfeccion());
                    return !fecha.before(desde) && !fecha.after(hasta);
                })
                .filter(r -> r.getMedicamentos().stream()
                        .anyMatch(mp -> mp.getMedicamento().getNombre().equalsIgnoreCase(medicamento)))
                .collect(Collectors.groupingBy(Receta::getEstado, Collectors.counting()));
    }

    public List<String> getListaMedicamentos() {
        return Service.instance().getRecetas().stream()
                .flatMap(r -> r.getMedicamentos().stream())
                .map(mp -> mp.getMedicamento().getNombre())
                .distinct()
                .sorted()
                .toList();
    }

    public void refrescarGraficas() {
        support.firePropertyChange(GRAFICAS, null, null);
    }
}
