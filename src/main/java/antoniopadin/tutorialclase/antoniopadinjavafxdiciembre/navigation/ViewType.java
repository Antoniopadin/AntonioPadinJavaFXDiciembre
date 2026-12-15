package antoniopadin.tutorialclase.antoniopadinjavafxdiciembre.navigation;

public enum ViewType {
    ;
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
