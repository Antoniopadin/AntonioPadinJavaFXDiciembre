module antoniopadin.tutorialclase.antoniopadinjavafxdiciembre {
    requires javafx.controls;
    requires javafx.fxml;


    opens antoniopadin.tutorialclase.antoniopadinjavafxdiciembre to javafx.fxml;
    exports antoniopadin.tutorialclase.antoniopadinjavafxdiciembre;
}