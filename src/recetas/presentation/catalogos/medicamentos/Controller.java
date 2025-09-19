package recetas.presentation.catalogos.medicamentos;

import recetas.logic.Medicamento;
import recetas.logic.Service;

import javax.swing.*;
import java.util.List;

public class Controller {
    private final View view;
    private final Model model;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public void agregarMedicamento(String codigo, String nombre, String presentacion) {
        try {
            if (codigo.isBlank() || nombre.isBlank() || presentacion.isBlank())
                throw new RuntimeException("Todos los campos son obligatorios");

            Medicamento m = new Medicamento(codigo, nombre, presentacion);
            Service.instance().saveMedicamento(m);
            Service.instance().store();
            model.setMedicamentos(Service.instance().getMedicamentos());
            view.refrescarTabla(model.getMedicamentos());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view.getPanel(), e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Borrar medicamento por código (usando campo de búsqueda)
    public void eliminarMedicamento(String codigo) {
        try {
            if (codigo.isBlank())
                throw new RuntimeException("Debe ingresar un código para borrar");

            Service.instance().deleteMedicamento(codigo);
            Service.instance().store();
            model.setMedicamentos(Service.instance().getMedicamentos());
            view.refrescarTabla(model.getMedicamentos());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view.getPanel(), e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void buscarMedicamentos(String filtro) {
        List<Medicamento> resultados = Service.instance().findMedicamentos(filtro);
        model.setMedicamentos(resultados); // actualiza el modelo
        view.refrescarTabla(resultados);    // refresca la tabla en la vista
    }

    public void generarReporte(String filtro) {
        List<Medicamento> lista = (filtro == null || filtro.isBlank()) ?
                Service.instance().getMedicamentos() : Service.instance().findMedicamentos(filtro);

        StringBuilder sb = new StringBuilder("Medicamentos:\n");
        for (Medicamento m : lista) {
            sb.append(m.getCodigo()).append(" - ")
                    .append(m.getNombre()).append(" - ")
                    .append(m.getPresentacion()).append("\n");
        }
        JOptionPane.showMessageDialog(view.getPanel(), sb.toString());
    }
}
