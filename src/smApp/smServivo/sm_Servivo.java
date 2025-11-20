package smApp.smServivo;

public abstract class sm_Servivo {
    protected String sm_nombre;
    protected String sm_genero;

    public String getSm_nombre() {
        return sm_nombre;
    }

    public String getSm_genero(String nuevoGenero) {
        if (!nuevoGenero.equals("hombre")) {
            throw new IllegalArgumentException("Error: El género debe ser 'hombre' para esta clasificación.");
        }
        this.sm_genero = nuevoGenero;
        return sm_genero;
    }

    public void setSm_genero(String sm_genero) {

        this.sm_genero = sm_genero;
    }

    public sm_Servivo(String sm_nombre, String sm_genero) {
        this.sm_nombre = sm_nombre;
        this.sm_genero = sm_genero;
    }

}
