package recetas.presentation.catalogos.medicos;

import recetas.AbstractTableModel;
import recetas.logic.Medico;
import java.util.List;

public class MedicoTableModel extends AbstractTableModel<Medico> {

    public static final int ID = 0;
    public static final int NOMBRE = 1;
    public static final int ESPECIALIDAD = 2;

    public MedicoTableModel(int[] cols, List<Medico> rows) {
        super(cols, rows);
    }

    @Override
    protected Object getPropetyAt(Medico m, int col) {
        switch (col) {
            case ID: return m.getId();
            case NOMBRE: return m.getNombre();
            case ESPECIALIDAD: return m.getEspecialidad();
            default: return "";
        }
    }

    @Override
    protected void initColNames() {
        colNames = new String[3]; // 🔹 solo 3 columnas
        colNames[ID] = "ID";
        colNames[NOMBRE] = "Nombre";
        colNames[ESPECIALIDAD] = "Especialidad";
    }

    public void setRows(List<Medico> rows) {
        this.rows = rows;
        fireTableDataChanged();
    }
}
