package recetas.logic;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import recetas.data.LocalDateAdapter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Receta {

    @XmlID
    @XmlAttribute
    private String id;

    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaConfeccion;

    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaRetiro;

    private String estado; // confeccionada, proceso, lista, entregada

    @XmlIDREF
    private Paciente paciente;

    @XmlElementWrapper(name = "medicamentos")
    @XmlElement(name = "medicamentoPrescrito")
    private List<MedicamentoPrescrito> medicamentos;

    public Receta() {
        this.medicamentos = new ArrayList<>();
    }

    public Receta(String id, LocalDate fechaConfeccion, LocalDate fechaRetiro, String estado, Paciente paciente) {
        this.id = id;
        this.fechaConfeccion = fechaConfeccion;
        this.fechaRetiro = fechaRetiro;
        this.estado = estado;
        this.paciente = paciente;
        this.medicamentos = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDate getFechaConfeccion() { return fechaConfeccion; }
    public void setFechaConfeccion(LocalDate fechaConfeccion) { this.fechaConfeccion = fechaConfeccion; }

    public LocalDate getFechaRetiro() { return fechaRetiro; }
    public void setFechaRetiro(LocalDate fechaRetiro) { this.fechaRetiro = fechaRetiro; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public List<MedicamentoPrescrito> getMedicamentos() { return medicamentos; }
    public void setMedicamentos(List<MedicamentoPrescrito> medicamentos) { this.medicamentos = medicamentos; }
}