package recetas.data;

import recetas.logic.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "data")
@XmlAccessorType(XmlAccessType.FIELD)
public class Data {

    @XmlElementWrapper(name = "usuarios")
    @XmlElement(name = "usuario")
    private List<Usuario> usuarios = new ArrayList<>();

    @XmlElementWrapper(name = "medicamentos")
    @XmlElement(name = "medicamento")
    private List<Medicamento> medicamentos = new ArrayList<>();

    @XmlElementWrapper(name = "medicos")
    @XmlElement(name = "medico")
    private List<Medico> medicos = new ArrayList<>();

    @XmlElementWrapper(name = "pacientes")
    @XmlElement(name = "paciente")
    private List<Paciente> pacientes = new ArrayList<>();

    @XmlElementWrapper(name = "farmaceutas")
    @XmlElement(name = "farmaceuta")
    private List<Farmaceuta> farmaceutas = new ArrayList<>();

    @XmlElementWrapper(name = "recetas")
    @XmlElement(name = "receta")
    private List<Receta> recetas = new ArrayList<>();

    public Data() {
        usuarios.add(new Usuario("med1", "med1", "medico"));
        usuarios.add(new Usuario("farm1", "farm1", "farmaceuta"));
        usuarios.add(new Usuario("admin1", "admin1", "admin"));

        medicamentos.add(new Medicamento("A001", "Paracetamol", "500mg tabletas"));
        medicamentos.add(new Medicamento("A002", "Ibuprofeno", "400mg tabletas"));
        medicamentos.add(new Medicamento("A003", "Amoxicilina", "500mg cápsulas"));
        medicamentos.add(new Medicamento("A004", "Famotidina", "100mg tabletas"));
        medicamentos.add(new Medicamento("A005", "Dexametasona", "500mg tabletas"));
        medicamentos.add(new Medicamento("A006", "Tioconazol", "300mg tabletas"));

        medicos.add(new Medico("med1", "Dra. Laura Pérez", "Medicina General"));
        medicos.add(new Medico("med2", "Dr. Jorge Solís", "Pediatría"));

        pacientes.add(new Paciente("p1", "Ana Gómez", LocalDate.of(1990, 5, 10), "8888-1111"));
        pacientes.add(new Paciente("p2", "Luis Rojas", LocalDate.of(1985, 3, 20), "8888-2222"));

        farmaceutas.add(new Farmaceuta("farm1", "Carlos Mora", "farm1"));
        farmaceutas.add(new Farmaceuta("farm2", "María Vargas", "farm2"));

        recetas.add(crearReceta("R001", LocalDate.now().minusMonths(3), "lista", pacientes.get(0), medicamentos.get(0), 10));
        recetas.add(crearReceta("R002", LocalDate.now().minusMonths(2), "entregada", pacientes.get(1), medicamentos.get(1), 15));
        recetas.add(crearReceta("R003", LocalDate.now().minusMonths(2), "proceso", pacientes.get(0), medicamentos.get(2), 8));
        recetas.add(crearReceta("R004", LocalDate.now().minusMonths(1), "lista", pacientes.get(1), medicamentos.get(3), 20));
        recetas.add(crearReceta("R005", LocalDate.now().minusWeeks(3), "entregada", pacientes.get(0), medicamentos.get(4), 5));
        recetas.add(crearReceta("R006", LocalDate.now().minusWeeks(2), "lista", pacientes.get(1), medicamentos.get(5), 12));
        recetas.add(crearReceta("R007", LocalDate.now().minusDays(10), "proceso", pacientes.get(0), medicamentos.get(0), 18));
        recetas.add(crearReceta("R008", LocalDate.now().minusDays(5), "entregada", pacientes.get(1), medicamentos.get(1), 7));
        recetas.add(crearReceta("R009", LocalDate.now().minusDays(2), "lista", pacientes.get(0), medicamentos.get(2), 9));

        recetas.add(crearReceta("R010", LocalDate.now(), "confeccionada", pacientes.get(0), medicamentos.get(3), 6));
        recetas.add(crearReceta("R011", LocalDate.now(), "confeccionada", pacientes.get(1), medicamentos.get(4), 8));
    }

    private Receta crearReceta(String codigo, LocalDate fechaConf, String estado, Paciente paciente, Medicamento med, int cantidad) {
        Receta r = new Receta(codigo, fechaConf, fechaConf.plusDays(1), estado, paciente);
        r.getMedicamentos().add(new MedicamentoPrescrito(med, cantidad, "1 c/8h", cantidad / 2));
        return r;
    }

    public List<Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuario> usuarios) { this.usuarios = usuarios; }

    public List<Medicamento> getMedicamentos() { return medicamentos; }
    public void setMedicamentos(List<Medicamento> medicamentos) { this.medicamentos = medicamentos; }

    public List<Medico> getMedicos() { return medicos; }
    public void setMedicos(List<Medico> medicos) { this.medicos = medicos; }

    public List<Paciente> getPacientes() { return pacientes; }
    public void setPacientes(List<Paciente> pacientes) { this.pacientes = pacientes; }

    public List<Farmaceuta> getFarmaceutas() { return farmaceutas; }
    public void setFarmaceutas(List<Farmaceuta> farmaceutas) { this.farmaceutas = farmaceutas; }

    public List<Receta> getRecetas() { return recetas; }
    public void setRecetas(List<Receta> recetas) { this.recetas = recetas; }

    public void save() throws Exception { XmlPersister.instance().save(this); }
    public static Data load() throws Exception { return XmlPersister.instance().load(); }
}