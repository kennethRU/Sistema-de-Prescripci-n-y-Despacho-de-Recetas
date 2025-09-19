package recetas.logic;

import recetas.data.Data;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private static Service theInstance;
    private Data data;
    private final PropertyChangeSupport support;


    public static Service instance() {
        if (theInstance == null) theInstance = new Service();
        return theInstance;
    }

    private Service() {
        support = new PropertyChangeSupport(this);

        try {
            data = Data.load();
            try {
                store();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
            data = new Data();
            try {
                store();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }


    public void addPropertyChangeListener(PropertyChangeListener l) {
        support.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        support.removePropertyChangeListener(l);
    }

    public void store() throws Exception {
        data.save();
    }

    public Usuario login(String id, String clave) throws Exception {
        return data.getUsuarios().stream()
                .filter(u -> u.getId().equals(id) && u.getClave().equals(clave))
                .findFirst()
                .orElseThrow(() -> new Exception("Usuario o clave incorrecta"));
    }

    public void registrarUsuario(String id, String tipo) throws Exception {
        if (id == null || id.isBlank()) throw new Exception("El ID no puede estar vacío.");

        boolean existe = data.getUsuarios().stream()
                .anyMatch(u -> u.getId().equals(id));

        if (existe) throw new Exception("Ya existe un usuario con ese ID.");

        Usuario nuevo = new Usuario(id, id, tipo);
        data.getUsuarios().add(nuevo);
        store();
    }


    public void cambiarClave(String id, String nuevaClave) throws Exception {
        Usuario u = data.getUsuarios().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new Exception("Usuario no encontrado"));
        u.setClave(nuevaClave);
    }


    public List<Medico> getMedicos() { return data.getMedicos(); }

    public void saveMedico(Medico m) throws Exception {
        if (m.getId() == null || m.getId().isBlank()) throw new Exception("Id requerido");
        Medico existente = data.getMedicos().stream()
                .filter(x -> x.getId().equals(m.getId()))
                .findFirst().orElse(null);
        if (existente == null) {
            data.getMedicos().add(m);
            registrarUsuario(m.getId(), "medico");
        } else {
            existente.setNombre(m.getNombre());
            existente.setEspecialidad(m.getEspecialidad());
        }
    }

    public void deleteMedico(String id) throws Exception {
        boolean removed = data.getMedicos().removeIf(x -> x.getId().equals(id));
        if (!removed) throw new Exception("Médico no encontrado");
    }
    public List<Medicamento> getMedicamentos() {
        return new ArrayList<>(data.getMedicamentos());
    }

    public void saveMedicamento(Medicamento m) throws Exception {
        if (m.getCodigo() == null || m.getCodigo().isBlank())
            throw new Exception("Código requerido");

        List<Medicamento> lista = data.getMedicamentos();
        Medicamento existente = lista.stream()
                .filter(x -> x.getCodigo().equals(m.getCodigo()))
                .findFirst()
                .orElse(null);

        if (existente == null) {
            lista.add(m); // nuevo medicamento
        } else {
            existente.setNombre(m.getNombre());
            existente.setPresentacion(m.getPresentacion());
        }
    }

    public void deleteMedicamento(String codigo) throws Exception {
        List<Medicamento> lista = data.getMedicamentos();
        boolean removed = lista.removeIf(x -> x.getCodigo().equals(codigo));
        if (!removed) throw new Exception("Medicamento no encontrado");
    }

    public List<Medicamento> findMedicamentos(String filtro) {
        if (filtro == null || filtro.isBlank()) return getMedicamentos();

        return data.getMedicamentos().stream()
                .filter(m -> m.getCodigo().toLowerCase().contains(filtro.toLowerCase()) ||
                        m.getNombre().toLowerCase().contains(filtro.toLowerCase()) ||
                        m.getPresentacion().toLowerCase().contains(filtro.toLowerCase()))
                .toList();
    }

    // --------- Catálogos: Pacientes ----------
    public List<Paciente> getPacientes() { return data.getPacientes(); }

    public void savePaciente(Paciente p) throws Exception {
        if (p.getId() == null || p.getId().isBlank()) throw new Exception("Id requerido");
        Paciente existente = data.getPacientes().stream()
                .filter(x -> x.getId().equals(p.getId()))
                .findFirst().orElse(null);
        if (existente == null) {
            data.getPacientes().add(p);
        } else {
            existente.setNombre(p.getNombre());
            existente.setFechaNacimiento(p.getFechaNacimiento());
            existente.setTelefono(p.getTelefono());
        }
    }

    public void deletePaciente(String id) throws Exception {
        boolean removed = data.getPacientes().removeIf(x -> x.getId().equals(id));
        if (!removed) throw new Exception("Paciente no encontrado");
    }

    // --------- Catálogos: Farmaceutas ----------
    public List<Farmaceuta> getFarmaceutas() { return data.getFarmaceutas(); }

    public void saveFarmaceuta(Farmaceuta f) throws Exception {
        if (f.getId() == null || f.getId().isBlank()) throw new Exception("Id requerido");
        Farmaceuta existente = data.getFarmaceutas().stream()
                .filter(x -> x.getId().equals(f.getId()))
                .findFirst().orElse(null);
        if (existente == null) {
            data.getFarmaceutas().add(f);
            registrarUsuario(f.getId(), "farmaceuta");
        } else {
            existente.setClave(f.getClave());
            existente.setNombre(f.getNombre());
        }
    }

    public void updateFarmaceuta(Farmaceuta f) throws Exception {
        if (f.getId() == null || f.getId().isBlank()) throw new Exception("Id requerido");
        Farmaceuta existente = data.getFarmaceutas().stream()
                .filter(x -> x.getId().equals(f.getId()))
                .findFirst()
                .orElse(null);
        if (existente == null) {
            throw new Exception("Farmaceuta no encontrado");
        } else {
            existente.setNombre(f.getNombre());
            existente.setClave(f.getClave());
        }
    }

    public void deleteFarmaceuta(String id) throws Exception {
        boolean removed = data.getFarmaceutas().removeIf(x -> x.getId().equals(id));
        if (!removed) throw new Exception("Farmaceuta no encontrado");
    }

    // --------- Recetas ----------
    public List<Receta> getRecetas() { return data.getRecetas(); }

    public void saveReceta(Receta r) throws Exception {
        if (r.getId() == null || r.getId().isBlank())
            throw new Exception("Id de receta requerido");

        Receta existente = data.getRecetas().stream()
                .filter(x -> x.getId().equals(r.getId()))
                .findFirst().orElse(null);

        if (existente == null) {
            data.getRecetas().add(r);
        } else {
            existente.setFechaConfeccion(r.getFechaConfeccion());
            existente.setFechaRetiro(r.getFechaRetiro());
            existente.setEstado(r.getEstado());
            existente.setPaciente(r.getPaciente());
            existente.setMedicamentos(r.getMedicamentos());
        }

        store(); 
        support.firePropertyChange("recetas", null, getRecetas());
    }

    public void marcarEntregada(Receta r) {
        r.setEstado("entregada");
        r.setFechaRetiro(LocalDate.now());

        try {
            store(); // guardar persistencia
        } catch (Exception e) {
            e.printStackTrace();
        }

        support.firePropertyChange("recetas", null, getRecetas());
    }


}