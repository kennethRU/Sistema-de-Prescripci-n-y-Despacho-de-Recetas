package recetas.presentation.catalogos.farmaceutas;

import recetas.AbstractTableModel;
import recetas.logic.Farmaceuta;

import java.util.List;

public class FarmaceutaTableModel extends AbstractTableModel<Farmaceuta> {

    public static final int ID = 0;
    public static final int NOMBRE = 1;
    public static final int CLAVE = 2;

    public FarmaceutaTableModel(int[] cols, List<Farmaceuta> rows) {
        super(cols, rows);
    }

    @Override
    protected Object getPropetyAt(Farmaceuta f, int col) {
        return switch (col) {
            case ID -> f.getId();
            case NOMBRE -> f.getNombre();
            case CLAVE -> f.getClave();
            default -> "";
        };
    }

    @Override
    protected void initColNames() {
        colNames = new String[3];
        colNames[ID] = "ID";
        colNames[NOMBRE] = "Nombre";
        colNames[CLAVE] = "Clave";
    }

    public void setRows(List<Farmaceuta> rows) {
        this.rows = rows;
        fireTableDataChanged();
    }
}