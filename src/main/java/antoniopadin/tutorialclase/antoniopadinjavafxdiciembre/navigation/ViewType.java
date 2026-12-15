package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation;

public enum ViewType {

    BIENVENIDA("bienvenida-view.fxml", "Bienvenida"),
    LOGIN("login-view.fxml", "Login");

    private static final String CARPETAS_VISTAS =
                "/antoniopadin/tutorialclase/antoniopadinjavafxdiciembre/";

    private final String archivoFXML;
    private final String titulo;


    ViewType(String archivoFXML, String titulo) {
        this.archivoFXML = archivoFXML;
        this.titulo = titulo;
    }


    public String getRutaFXML() {
        return CARPETAS_VISTAS + archivoFXML;
    }

    public String getTitulo() {
        return titulo;
    }

}
