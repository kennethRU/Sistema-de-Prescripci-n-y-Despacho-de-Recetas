package recetas.presentation.login;

import recetas.logic.Service;
import recetas.logic.Usuario;

import javax.swing.*;
import java.util.function.Consumer;

public class Controller {
    private final Model model;
    private final View view;
    private Consumer<Usuario> onLoginSuccess;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        view.setController(this);
        view.setModel(model);
    }

    public void login(String id, String clave) {
        try {
            // Validación básica
            if (id == null || id.isBlank() || clave == null || clave.isBlank()) {
                model.setError("Debe ingresar usuario y clave.");
                JOptionPane.showMessageDialog(view,
                        "Debe ingresar usuario y clave.",
                        "Login inválido",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Intentar login
            Usuario usuario = Service.instance().login(id, clave);
            model.setUsuario(usuario);

            JOptionPane.showMessageDialog(view,
                    "Bienvenido " + usuario.getId() + " (" + usuario.getTipo() + ")",
                    "Login exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (onLoginSuccess != null) {
                onLoginSuccess.accept(usuario);
            }

        } catch (Exception ex) {
            model.setError(ex.getMessage());
            JOptionPane.showMessageDialog(view,
                    "Error: " + ex.getMessage(),
                    "Login",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void changePassword(String actual, String nueva, String confirmacion) {
        Usuario usuario = model.getUsuario();
        if (usuario == null) {
            model.setError("No hay usuario logueado");
            JOptionPane.showMessageDialog(view,
                    "No hay usuario logueado",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (actual == null || actual.isBlank() ||
                nueva == null || nueva.isBlank() ||
                confirmacion == null || confirmacion.isBlank()) {
            model.setError("Todos los campos son requeridos");
            JOptionPane.showMessageDialog(view,
                    "Todos los campos son requeridos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!nueva.equals(confirmacion)) {
            model.setError("La confirmación no coincide");
            JOptionPane.showMessageDialog(view,
                    "La confirmación no coincide",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!usuario.getClave().equals(actual)) {
            model.setError("Clave actual incorrecta");
            JOptionPane.showMessageDialog(view,
                    "Clave actual incorrecta",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            Service.instance().cambiarClave(usuario.getId(), nueva);
            usuario.setClave(nueva);
            Service.instance().store();
            model.setOk("Clave cambiada con éxito");
            JOptionPane.showMessageDialog(view,
                    "Clave cambiada con éxito",
                    "Confirmación",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            model.setError(e.getMessage());
            JOptionPane.showMessageDialog(view,
                    "Error: " + e.getMessage(),
                    "Cambio de clave",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void setOnLoginSuccess(Consumer<Usuario> callback) {
        this.onLoginSuccess = callback;
    }
}