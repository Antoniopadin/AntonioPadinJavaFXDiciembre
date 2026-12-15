package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.controllers;

import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationAware;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.Objects;

public class BienvenidaController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private Label lblSaludo;

    @FXML
    private void saludar() {
        lblSaludo.setText("Bienvenido, Alumno");
    }



}
