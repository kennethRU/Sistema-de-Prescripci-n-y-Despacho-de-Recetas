package recetas.presentation.acercade;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class View extends JPanel{
    private Controller controller;
    private Model model;
    private JPanel panel;
    private JLabel info;
    private JLabel titulo;
    private JLabel imagen;

    public View(){

        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), "Acerca De",
                TitledBorder.LEFT, TitledBorder.TOP));
    }

    public JPanel getPanel(){return panel;}
    public void setController(Controller controller) { this.controller = controller; }

    public void setModel(Model model) {
        this.model = model;
    }
}
