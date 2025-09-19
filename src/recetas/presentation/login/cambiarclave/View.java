package recetas.presentation.login.cambiarclave;
import recetas.presentation.login.Controller;
import recetas.presentation.login.Model;

import javax.swing.*;
import java.awt.event.*;

public class View extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JLabel claveAc;
    private JLabel nuevaClave;
    private JLabel finalClave;
    private JPasswordField passwordFinal;
    private JTextField passwordNueva;
    private JTextField passwordActual;
    private Controller controller;
    private Model model;
    public View() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }
    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setModel(Model model) {
        this.model = model;
    }
    private boolean validateFields() {
        boolean valid = true;

        if (passwordActual.getText().trim().isEmpty()) {
            passwordActual.setBackground(new java.awt.Color(255, 102, 102)); // rojo error
            valid = false;
        } else {
            passwordActual.setBackground(null);
        }

        if (passwordNueva.getText().trim().isEmpty()) {
            passwordNueva.setBackground(new java.awt.Color(255, 102, 102));
            valid = false;
        } else {
            passwordNueva.setBackground(null);
        }

        if (!passwordNueva.getText().equals(new String(passwordFinal.getPassword()))) {
            passwordFinal.setBackground(new java.awt.Color(255, 102, 102));
            valid = false;
        } else {
            passwordFinal.setBackground(null);
        }

        return valid;
    }

    private void onOK() {
        String actual = passwordActual.getText().trim();
        String nueva = passwordNueva.getText().trim();
        String confirm = new String(passwordFinal.getPassword());

        if (validateFields() && controller != null) {
            controller.changePassword(actual, nueva, confirm);
            dispose();
        }
    }


    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        View dialog = new View();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
