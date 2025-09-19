package recetas;

import recetas.presentation.login.Model;
import recetas.presentation.login.View;
import recetas.presentation.login.Controller;

import recetas.presentation.catalogos.medicos.*;
import recetas.presentation.catalogos.pacientes.*;
import recetas.presentation.catalogos.medicamentos.*;
import recetas.presentation.catalogos.farmaceutas.*;
import recetas.presentation.dashboard.*;
import recetas.presentation.acercade.*;

import recetas.presentation.prescripcion.*;
import recetas.presentation.despacho.*;
import recetas.presentation.historico.*;

import recetas.logic.Usuario;

import javax.swing.*;
import java.awt.*;

public class Application {
    public static final Color BACKGROUND_ERROR = Color.RED;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
                UIManager.put("TabbedPane.font", new Font("SansSerif", Font.PLAIN, 11));
                UIManager.put("TabbedPane.tabInsets", new Insets(2, 4, 2, 4));
            } catch (Exception ignored) {}

            Model loginModel = new Model();
            View loginView = new View();
            Controller loginController = new Controller(loginView, loginModel);

            JFrame loginFrame = new JFrame("Sistema de Recetas - Login");
            loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            loginFrame.setContentPane(loginView);
            loginFrame.pack();
            loginFrame.setLocationRelativeTo(null);
            loginFrame.setVisible(true);

            loginController.setOnLoginSuccess(usuario -> {
                loginFrame.dispose();

                JTabbedPane tabbedPane = new JTabbedPane();

                var acercadeView = new recetas.presentation.acercade.View();
                var acercadeModel = new recetas.presentation.acercade.Model();
                new recetas.presentation.acercade.Controller(acercadeView, acercadeModel);

                var dashboardView = new recetas.presentation.dashboard.View();
                var dashboardModel = new recetas.presentation.dashboard.Model();
                var dashboardController = new recetas.presentation.dashboard.Controller(dashboardView, dashboardModel);
                dashboardController.setUsuario(usuario);

                String rol = usuario.getTipo();

                switch (rol) {
                    case "admin":
                        var medicosView = new recetas.presentation.catalogos.medicos.View();
                        var medicosModel = new recetas.presentation.catalogos.medicos.Model();
                        new recetas.presentation.catalogos.medicos.Controller(medicosView, medicosModel);
                        medicosView.setModel(medicosModel);

                        var farmaceutasView = new recetas.presentation.catalogos.farmaceutas.View();
                        var farmaceutasModel = new recetas.presentation.catalogos.farmaceutas.Model();
                        new recetas.presentation.catalogos.farmaceutas.Controller(farmaceutasView, farmaceutasModel);
                        farmaceutasView.setModel(farmaceutasModel);

                        var pacientesView = new recetas.presentation.catalogos.pacientes.View();
                        var pacientesModel = new recetas.presentation.catalogos.pacientes.Model();
                        new recetas.presentation.catalogos.pacientes.Controller(pacientesView, pacientesModel);
                        pacientesView.setModel(pacientesModel);

                        var medicamentosView = new recetas.presentation.catalogos.medicamentos.View();
                        var medicamentosModel = new recetas.presentation.catalogos.medicamentos.Model();
                        new recetas.presentation.catalogos.medicamentos.Controller(medicamentosView, medicamentosModel);
                        medicamentosView.setModel(medicamentosModel);

                        var historicoViewAdmin = new recetas.presentation.historico.View();
                        var historicoModelAdmin = new recetas.presentation.historico.Model();
                        new recetas.presentation.historico.Controller(historicoViewAdmin, historicoModelAdmin);


                        tabbedPane.addTab("Médicos", loadIcon("/resources/medico.png"), medicosView.getPanel());
                        tabbedPane.addTab("Farmaceutas", loadIcon("/resources/farmaceutico.png"), farmaceutasView.getPanel());
                        tabbedPane.addTab("Pacientes", loadIcon("/resources/paciente.png"), pacientesView.getPanel());
                        tabbedPane.addTab("Medicamentos", loadIcon("/resources/medicamento.png"), medicamentosView.getPanel());
                        tabbedPane.addTab("Dashboard", loadIcon("/resources/dashboard.png"), dashboardView.getPanel());
                        tabbedPane.addTab("Histórico", loadIcon("/resources/historico.png"), historicoViewAdmin.getPanel());
                        tabbedPane.addTab("Acerca de", loadIcon("/resources/iconAcercaDe.png"), acercadeView.getPanel());

                        break;

                    case "medico":
                        var presView = new recetas.presentation.prescripcion.View();
                        var presModel = new recetas.presentation.prescripcion.Model();
                        var presController = new recetas.presentation.prescripcion.Controller(presView, presModel);
                        presView.setController(presController);
                        presView.setModel(presModel);

                        var historicoViewMed = new recetas.presentation.historico.View();
                        var historicoModelMed = new recetas.presentation.historico.Model();
                        new recetas.presentation.historico.Controller(historicoViewMed, historicoModelMed);

                        tabbedPane.addTab("Preescribir",loadIcon("/resources/prescribir.png"), presView.panel);
                        tabbedPane.addTab("Dashboard", loadIcon("/resources/dashboard.png"),dashboardView.getPanel());
                        tabbedPane.addTab("Histórico", loadIcon("/resources/historico.png"),historicoViewMed.getPanel());
                        tabbedPane.addTab("Acerca de", loadIcon("/resources/iconAcercaDe.png"), acercadeView.getPanel());
                        break;

                    case "farmaceuta":
                        var despachoView = new recetas.presentation.despacho.View();
                        var despachoModel = new recetas.presentation.despacho.Model();
                        var despachoController = new recetas.presentation.despacho.Controller(despachoModel, despachoView);

                        var historicoViewFarm = new recetas.presentation.historico.View();
                        var historicoModelFarm = new recetas.presentation.historico.Model();
                        new recetas.presentation.historico.Controller(historicoViewFarm, historicoModelFarm);

                        tabbedPane.addTab("Despacho", loadIcon("/resources/despacho.png"),despachoView.getPanel());
                        tabbedPane.addTab("Dashboard",loadIcon("/resources/dashboard.png"), dashboardView.getPanel());
                        tabbedPane.addTab("Histórico", loadIcon("/resources/historico.png"),historicoViewFarm.getPanel());
                        tabbedPane.addTab("Acerca de", loadIcon("/resources/iconAcercaDe.png"), acercadeView.getPanel());
                        break;

                    default:
                        tabbedPane.addTab("Acerca de", loadIcon("/resources/iconAcercaDe.png"), acercadeView.getPanel());
                        break;
                }

                JFrame mainFrame = new JFrame("Sistema de Recetas");
                mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                mainFrame.setContentPane(tabbedPane);
                mainFrame.setSize(900, 600);
                mainFrame.setLocationRelativeTo(null);
                mainFrame.setVisible(true);
            });
        });
    }

    private static Icon loadIcon(String path) {
        ImageIcon originalIcon = new ImageIcon(Application.class.getResource(path));
        Image scaledImage = originalIcon.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
}