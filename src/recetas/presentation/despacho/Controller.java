package recetas.presentation.despacho;

import recetas.logic.Receta;
import recetas.logic.Service;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {
    private final Model model;
    private final View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        this.view.setController(this);

        model.addPropertyChangeListener(evt -> {
            if (Model.RECETAS.equals(evt.getPropertyName())) {
                view.actualizarTabla(model.getRecetasElegibles());
            }
        });

        view.actualizarTabla(model.getRecetasElegibles());
    }

    public void buscarRecetasPorPaciente(String idPaciente) {
        if (idPaciente.isBlank()) {
            JOptionPane.showMessageDialog(view.getPanel(), "Ingrese el ID del paciente.");
            return;
        }

        List<Receta> todas = Service.instance().getRecetas();
        LocalDate hoy = LocalDate.now();

        List<Receta> filtradas = todas.stream()
                .filter(r -> r.getPaciente().getId().equalsIgnoreCase(idPaciente))
                .filter(r -> r.getEstado().equals("confeccionada") || r.getEstado().equals("lista"))
                .filter(r -> {
                    LocalDate retiro = r.getFechaRetiro();
                    if (retiro == null) return true;
                    return !retiro.isBefore(hoy.minusDays(30)) && !retiro.isAfter(hoy.plusDays(30));
                })
                .collect(Collectors.toList());

        if (filtradas.isEmpty()) {
            JOptionPane.showMessageDialog(view.getPanel(), "No hay recetas elegibles para este paciente.");
        }

        model.setRecetasElegibles(filtradas);
    }

    public void cambiarEstadoSeleccionado(String nuevoEstado) {
        int index = view.getRecetaSeleccionadaIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(view.getPanel(), "Selecciona una receta.");
            return;
        }

        Receta receta = model.getRecetasElegibles().get(index);
        String actual = receta.getEstado();

        if (!transicionValida(actual, nuevoEstado)) {
            JOptionPane.showMessageDialog(view.getPanel(),
                    "No se puede cambiar de '" + actual + "' a '" + nuevoEstado + "'.");
            return;
        }

        model.cambiarEstado(receta, nuevoEstado);
        JOptionPane.showMessageDialog(view.getPanel(),
                "Receta " + receta.getId() + " actualizada a estado '" + nuevoEstado + "'.");
    }

    private boolean transicionValida(String actual, String destino) {
        return switch (actual) {
            case "confeccionada" -> destino.equals("proceso");
            case "proceso" -> destino.equals("lista");
            case "lista" -> destino.equals("entregada");
            default -> false;
        };
    }
}
