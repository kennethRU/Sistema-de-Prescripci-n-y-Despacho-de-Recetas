package recetas.presentation.dashboard;

import recetas.logic.Usuario;

import java.util.Date;
import java.util.Map;
import java.time.Month;

public class Controller {
    private final Model model;
    private final View view;

    public Controller(View dashView, Model model) {
        this.model = model;
        this.view = dashView;
        dashView.setController(this);
        dashView.setModel(model);

        view.getMedicamentoCombo().addActionListener(e -> aplicarFiltros());
        view.getCalendarioDesde().addDateChangeListener(e -> aplicarFiltros());
        view.getCalendarioHasta().addDateChangeListener(e -> aplicarFiltros());

        aplicarFiltros(); // inicializa con datos filtrados
    }

    public void setUsuario(Usuario usuario) {
        model.setUsuario(usuario);
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        String medicamento = (String) view.getMedicamentoCombo().getSelectedItem();
        Date desde = java.sql.Date.valueOf(view.getCalendarioDesde().getDate());
        Date hasta = java.sql.Date.valueOf(view.getCalendarioHasta().getDate());

        Map<String, Map<Month, Integer>> comparativoFiltrado = model.getComparativoFiltrado(desde, hasta);
        view.actualizarTablaComparativa(comparativoFiltrado);
        view.getDashboardPanel().actualizarGraficoComparativo(comparativoFiltrado);

        Map<String, Long> estados = model.getRecetasPorEstado(medicamento, desde, hasta);
        if (estados != null) {
            view.getDashboardPanel().actualizarPastel(estados);
        }
    }
}
