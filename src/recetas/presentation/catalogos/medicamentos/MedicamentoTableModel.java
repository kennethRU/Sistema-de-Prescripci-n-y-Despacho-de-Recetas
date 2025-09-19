package recetas.presentation.catalogos.medicamentos;

import recetas.logic.Medicamento;
import recetas.AbstractTableModel;
import java.util.List;

public class MedicamentoTableModel extends AbstractTableModel<Medicamento> {

    // Definición de columnas
    public static final int CODIGO = 0;
    public static final int NOMBRE = 1;
    public static final int PRESENTACION = 2;

    public MedicamentoTableModel(int[] cols, List<Medicamento> rows) {
        super(cols, rows);
    }

    @Override
    protected void initColNames() {
        colNames = new String[]{"Código", "Nombre", "Presentación"};
    }

    @Override
    protected Object getPropetyAt(Medicamento m, int col) {
        switch (cols[col]) {
            case CODIGO: return m.getCodigo();
            case NOMBRE: return m.getNombre();
            case PRESENTACION: return m.getPresentacion();
            default: return null;
        }
    }

    public void setRows(List<Medicamento> medicamentos) {
        this.rows = medicamentos;
        fireTableDataChanged();
    }
}
