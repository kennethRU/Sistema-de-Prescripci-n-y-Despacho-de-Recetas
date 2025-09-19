package recetas.presentation.catalogos.pacientes;

import recetas.logic.Paciente;
import recetas.AbstractTableModel;

import java.util.List;

public class PacienteTableModel extends AbstractTableModel<Paciente> {

    public static final int ID = 0;
    public static final int NOMBRE = 1;
    public static final int FECHANAC = 2;
    public static final int TELEFONO = 3;

    public PacienteTableModel(int[] cols, List<Paciente> rows) {
        super(cols, rows);
    }

    @Override
    protected Object getPropetyAt(Paciente p, int col) {
        return switch (cols[col]) {
            case ID -> p.getId();
            case NOMBRE -> p.getNombre();
            case FECHANAC -> p.getFechaNacimiento();
            case TELEFONO -> p.getTelefono();
            default -> null;
        };
    }

    @Override
    protected void initColNames() {
        colNames = new String[]{"ID", "Nombre", "Fecha Nac.", "Teléfono"};
    }

    public void setRows(List<Paciente> pacientes) {
        this.rows = pacientes;
        fireTableDataChanged();
    }
}
