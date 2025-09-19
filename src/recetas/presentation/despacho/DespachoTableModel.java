package recetas.presentation.despacho;

import recetas.AbstractTableModel;
import recetas.logic.Receta;

import java.util.List;

public class DespachoTableModel extends AbstractTableModel<Receta> {

    public static final int ID = 0;
    public static final int PACIENTE = 1;
    public static final int FECHA_RETIRO = 2;
    public static final int ESTADO = 3;

    public DespachoTableModel(int[] cols, List<Receta> rows) {
        super(cols, rows);
    }

    @Override
    protected Object getPropetyAt(Receta r, int col) {
        return switch (col) {
            case ID -> r.getId();
            case PACIENTE -> r.getPaciente().getNombre();
            case FECHA_RETIRO -> r.getFechaRetiro();
            case ESTADO -> r.getEstado();
            default -> "";
        };
    }

    @Override
    protected void initColNames() {
        colNames = new String[4];
        colNames[ID] = "ID";
        colNames[PACIENTE] = "Paciente";
        colNames[FECHA_RETIRO] = "Fecha Retiro";
        colNames[ESTADO] = "Estado";
    }

    public void setRows(List<Receta> rows) {
        this.rows = rows;
        fireTableDataChanged();
    }
}
