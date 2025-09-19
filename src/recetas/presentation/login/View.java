package recetas.presentation.login;

import javax.swing.*;

import recetas.logic.Service;
import recetas.logic.Usuario;
import recetas.presentation.login.View;
import static recetas.Application.BACKGROUND_ERROR;

public class View extends JPanel {
    private JPanel panel;
    private Controller controller;
    private Model model;

    private JTextField idField;
    private JPasswordField passwordField;
    private JButton ingresarButton;
    private JLabel errorLabel;
    private JLabel idLabel;
    private JLabel claveLabel;
    private JButton salirButton;
    private JButton cambiarButon;


    public View(){

        this.add(panel);

        ingresarButton.addActionListener(e -> {
            if (validateField()) {
                String id = idField.getText().trim();
                String clave = new String(passwordField.getPassword());
                if (controller != null) {
                    controller.login(id, clave);
                }
            }
        });
        salirButton.addActionListener(e -> System.exit(0));

        cambiarButon.addActionListener(e -> {
            String id = idField.getText().trim();
            String clave = new String(passwordField.getPassword());

            if (id.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Debe ingresar usuario y contraseña para continuar",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }


            // Hace que se haga login con los medicos y farmaceutas nuevos
            try {
                Usuario usuario = Service.instance().login(id, clave);
                model.setUsuario(usuario);

                recetas.presentation.login.cambiarclave.View changeDialog = new recetas.presentation.login.cambiarclave.View();

                changeDialog.setController(controller);
                changeDialog.setModel(model);

                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(panel);
                changeDialog.pack();
                changeDialog.setLocationRelativeTo(frame);
                changeDialog.setVisible(true);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

    }

    public JPanel getPanel() {
        return panel;
    }
    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
        model.addPropertyChangeListener(evt -> {
            if (Model.ERROR.equals(evt.getPropertyName())) {
                errorLabel.setText(model.getError());
            }
        });
    }

    public boolean validateField() {
        boolean valid = true;
        if (idField.getText().trim().isEmpty()) {
            valid = false;
            idField.setBackground(BACKGROUND_ERROR);
            idField.setToolTipText("Id requerido");
        } else {
            idField.setBackground(null);
            idField.setToolTipText(null);
        }

        if (new String(passwordField.getPassword()).trim().isEmpty()) {
            valid = false;
            passwordField.setBackground(BACKGROUND_ERROR);
            passwordField.setToolTipText("Contraseña requerida");
        } else {
            passwordField.setBackground(null);
            passwordField.setToolTipText(null);
        }
        if (!valid) {
            errorLabel.setText("Usuario o contraseña vacia");
        } else {
            errorLabel.setText("");
        }
        return valid;
    }
}
