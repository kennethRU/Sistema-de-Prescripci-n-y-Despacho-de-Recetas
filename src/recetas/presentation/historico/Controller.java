package recetas.presentation.historico;

import recetas.logic.Receta;
import recetas.logic.Service;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {
    private final Model model;
    private final View view;

    private String criterioActual = "";
    private String estadoActual = "Todos";

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public void buscarRecetas(String criterio, String estado) {
        this.criterioActual = criterio;
        this.estadoActual = estado;

        List<Receta> todas = Service.instance().getRecetas();

        List<Receta> filtradas = todas.stream()
                .filter(r -> criterio.isBlank() ||
                        r.getId().equalsIgnoreCase(criterio) ||
                        r.getPaciente().getId().equalsIgnoreCase(criterio) ||
                        r.getPaciente().getNombre().toLowerCase().contains(criterio.toLowerCase()))
                .filter(r -> estado.equals("Todos") || r.getEstado().equalsIgnoreCase(estado))
                .collect(Collectors.toList());

        model.setRecetas(filtradas);
    }

    public void mostrarDetalles(Receta receta) {
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(view.getPanel());
        DetallesDialog dialog = new DetallesDialog(parent, receta);
        dialog.setVisible(true);
    }

    public void refrescar() {
        buscarRecetas(criterioActual, estadoActual);
    }
}
