package smApp.smServivo.sm_Fanerozoico;

public class sm_Agnathans extends sm_Hagfishes {
    public sm_Agnathans(String sm_nombre, String sm_genero, boolean sm_TieneVertebras) throws InterruptedException {

        super(sm_nombre, sm_genero, sm_TieneVertebras);

        String nombreClase = this.getClass().getSimpleName();
        String nombreEsencial = nombreClase.replace("sm_", "");

        if (!sm_nombre.equals(nombreEsencial)) {

            throw new IllegalArgumentException(
                    "El nombre de la instancia debe coincidir con el nombre esencial de la clase (" + nombreEsencial
                            + ").");
        }

        System.out.println(nombreEsencial);
    }

    @Override
    public void ms_Saludar() {

        String nombreInstancia = this.getClass().getSimpleName().replace("sm_", "");

        if (this.sm_TieneVertebras == true && this.sm_genero.equals("hombre")
                && this.sm_nombre.equals(nombreInstancia)) {

            System.out.println(this.sm_nombre + " Saludando a todos\n" + this.sm_nombre + " Saludado a PAT_MIC"); //

        } else {
            System.out.println("No puedo hablar. Las condiciones no se cumplen."); //
        }
    }

}
