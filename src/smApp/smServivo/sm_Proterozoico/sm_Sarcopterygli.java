package smApp.smServivo.sm_Proterozoico;

import smApp.smServivo.sm_AnimalesVertebrados;

public class sm_Sarcopterygli extends sm_AnimalesVertebrados {

    public sm_Sarcopterygli(String ms_nombre, String ms_genero, boolean ms_TieneVertebras) throws InterruptedException {

        super(ms_nombre, ms_genero, ms_TieneVertebras);

        String nombreClase = this.getClass().getSimpleName();
        String nombreEsencial = nombreClase.replace("sm_", "");

        String indentacion = "  |  |  |";

        System.out.println(indentacion + "+--- " + nombreEsencial);

        String indentacionCarga = "  |  |  |  ";

        int porcentaje = 0;
        final int PASOS = 10;

        while (porcentaje <= 100) {

            String spinner;
            int etapa = (porcentaje / PASOS) % 3;

            switch (etapa) {
                case 0:
                    spinner = "o0o";
                    break;
                case 1:
                    spinner = "0oo";
                    break;
                case 2:
                    spinner = "oo0";
                    break;
                default:
                    spinner = "o0o";
            }

            System.out.print(indentacionCarga + " (*) Waiting de " + porcentaje + "% a 100% usar los signos " + spinner
                    + " para simular un movimiento de ida y vuelta del carácter '0'\r");

            porcentaje += PASOS;
            Thread.sleep(100);
        }

        System.out.println(indentacionCarga
                + " (*) Waiting de 100% a 100% usar los signos o0o para simular un movimiento de ida y vuelta del carácter '0' [Completado]");
        System.out.println(indentacion);
    }

    @Override
    public void ms_Saludar() {
        String nombreInstancia = this.getClass().getSimpleName().replace("sm_", "");

        if (this.sm_TieneVertebras == true && this.sm_genero.equals("hombre")
                && this.sm_nombre.equals(nombreInstancia)) {
            System.out.println(this.sm_nombre + " Saludando a todos\n" + this.sm_nombre + " Saludado a PAT_MIC");
        } else {
            System.out.println("No puedo hablar. Las condiciones no se cumplen.");
        }
    }

}
