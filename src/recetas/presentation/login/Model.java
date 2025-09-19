package recetas.presentation.login;

import recetas.logic.Usuario;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Model {
    public static final String USUARIO = "usuario";
    public static final String ERROR = "error";
    public static final String OK = "ok";

    private Usuario usuario;
    private String error;
    private String ok;
    private PropertyChangeSupport support;

    public Model() {
        support = new PropertyChangeSupport(this);
        usuario = null;
        error = "";
        ok = "";
    }
    public void setOk(String ok) {
        String old = this.OK;
        this.ok = ok;
        support.firePropertyChange(ok, old, ok);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void setUsuario(Usuario usuario) {
        Usuario old = this.usuario;
        this.usuario = usuario;
        support.firePropertyChange(USUARIO, old, usuario);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setError(String error) {
        String old = this.error;
        this.error = error;
        support.firePropertyChange(ERROR, old, error);
    }

    public String getError() {
        return error;
    }
}
