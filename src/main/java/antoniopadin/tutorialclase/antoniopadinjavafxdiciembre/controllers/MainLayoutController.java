package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.controllers;

import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationManager;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;

import java.util.Objects;

public class MainLayoutController {

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void cerrarSesion() {
        navigationManager.navegarA(ViewType.LOGIN);

    }



}
