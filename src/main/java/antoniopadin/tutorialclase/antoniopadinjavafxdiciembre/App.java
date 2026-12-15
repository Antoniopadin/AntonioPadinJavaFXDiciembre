package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre;

import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.controllers.MainLayoutController;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.NavigationManager;
import antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class App extends Application {

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }
     public void start(Stage stage) throws IOException {

         URL ubicacion = App.class.getResource("/antoniopadin/tutorialclase/antoniopadinjavafxdiciembre/main-layout.fxml/");

         if (ubicacion == null) {
             throw new IOException("No existe el FXML");
         }

         FXMLLoader loader = new FXMLLoader(ubicacion);
         BorderPane layoutPrincipal = loader.load();

         //2
         MainLayoutController controladorMenu = loader.getController();

         controladorMenu.setNavigationManager(navigationManager);

         //3
         NavigationManager manager = new NavigationManager(layoutPrincipal);


         //4
         navigationManager.navegarA(ViewType.LOGIN);

         //5
         Scene scene = new Scene(layoutPrincipal, 800, 600);

         stage.setTitle("Autenticación simulada");
         stage.setScene(scene);
         stage.show();

     }

     public static void main(String[] args) {
        launch(args);
     }




}
