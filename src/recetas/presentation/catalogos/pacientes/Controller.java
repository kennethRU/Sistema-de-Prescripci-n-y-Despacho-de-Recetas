package recetas.presentation.catalogos.pacientes;

import recetas.logic.Paciente;
import recetas.logic.Service;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {

    private final Model model;
    private final View view;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public void agregarPaciente(String id, String nombre, String fechaNacimientoStr, String telefono) {
        try {
            LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr); // formato yyyy-MM-dd
            Paciente p = new Paciente(id, nombre, fechaNacimiento, telefono);
            Service.instance().savePaciente(p);
            Service.instance().store();
            model.loadPacientes();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Elimina un paciente usando su ID
    public void eliminarPacientePorID(String id) {
        try {
            Service.instance().deletePaciente(id);
            Service.instance().store();
            model.loadPacientes();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void buscarPorNombreOID(String input) {
        if (input == null || input.isBlank()) {
            view.setModelSearchResults(model.getPacientes());
            return;
        }

        String texto = input.toLowerCase().trim();

        List<Paciente> encontrados = model.getPacientes().stream()
                .filter(p -> p.getId().toLowerCase().contains(texto) ||
                        p.getNombre().toLowerCase().contains(texto))
                .collect(Collectors.toList());

        view.setModelSearchResults(encontrados);

        if (encontrados.isEmpty()) {
            JOptionPane.showMessageDialog(view, "No se encontraron pacientes con ese criterio.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void generarReporte(String id) {
        try {
            List<Paciente> pacientes;
            if (id == null || id.isBlank()) {
                pacientes = model.getPacientes();
            } else {
                pacientes = model.getPacientes()
                        .stream()
                        .filter(p -> p.getId().equalsIgnoreCase(id))
                        .collect(Collectors.toList());
            }

            if (pacientes.isEmpty()) {
                JOptionPane.showMessageDialog(view, "No se encontraron pacientes", "Reporte", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder reporte = new StringBuilder("Reporte de Pacientes:\n\n");
            for (Paciente p : pacientes) {
                reporte.append(String.format("ID: %s, Nombre: %s, Fecha Nac.: %s, Teléfono: %s\n",
                        p.getId(), p.getNombre(), p.getFechaNacimiento(), p.getTelefono()));
            }

            JOptionPane.showMessageDialog(view, reporte.toString(), "Reporte", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al generar reporte", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

}
