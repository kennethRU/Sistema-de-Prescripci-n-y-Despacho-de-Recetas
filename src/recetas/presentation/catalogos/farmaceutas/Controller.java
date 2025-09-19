package recetas.presentation.catalogos.farmaceutas;

import recetas.logic.Farmaceuta;
import recetas.logic.Medico;
import recetas.logic.Service;

import javax.swing.*;
import java.util.List;

public class Controller {
    private final Model model;
    private final View view;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }
    public void buscarPorNombreOID(String input) {
        try {
            String texto = input.toLowerCase().trim();
            List<Farmaceuta> resultado = Service.instance().getFarmaceutas().stream()
                    .filter(m -> m.getId().toLowerCase().contains(texto) ||
                            m.getNombre().toLowerCase().contains(texto))
                    .toList();

            model.setFarmaFiltrados(resultado);
            view.actualizarTabla(resultado);

            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(view, "No se encontraron farmacéutas con ese criterio.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error en la búsqueda", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    public void agregarFarmaceuta(String id, String nombre, String clave) {
        try {
            Farmaceuta f = new Farmaceuta(id, nombre, clave);
            Service.instance().saveFarmaceuta(f);
            Service.instance().store();
            model.loadFarmaceutas();
            actualizarTabla();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarFarmaceuta(Farmaceuta f) {
        try {
            Service.instance().deleteFarmaceuta(f.getId());
            Service.instance().store();
            model.loadFarmaceutas();
            actualizarTabla();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void modificarFarmaceuta(Farmaceuta f) {
        try {
            Service.instance().updateFarmaceuta(f);
            Service.instance().store();
            model.loadFarmaceutas();
            actualizarTabla();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void actualizarTabla() {
        List<Farmaceuta> lista = model.getFarmaceutas();
        view.actualizarTabla(lista);
    }
}