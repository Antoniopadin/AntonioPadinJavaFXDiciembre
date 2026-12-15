package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.controllers;

import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationAware;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationManager;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Objects;

public class LoginController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void irABienvenida() {
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }

    @FXML
    private TextField txtNombre;

    @FXML
    private PasswordField txtContraseña;

    @FXML
    private void initialize() {
        txtNombre.textProperty().addListener(
                (observableValue, valorAntiguo, valorNuevo) -> {
                    txtContraseña.textProperty()
                }
        );
    }






}
