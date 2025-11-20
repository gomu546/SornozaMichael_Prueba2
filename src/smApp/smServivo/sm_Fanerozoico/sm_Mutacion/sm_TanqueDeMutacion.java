package smApp.smServivo.sm_Fanerozoico.sm_Mutacion;

import java.util.Random;

import smApp.smServivo.sm_Fanerozoico.sm_Agnathans;

public class sm_TanqueDeMutacion extends sm_Agnathans {
    public boolean sm_IA;
    private int sm_NivelMutacion;
    private int sm_TopeRadiacion;

    public sm_TanqueDeMutacion(String sm_nombre, String sm_genero, boolean sm_TieneVertebras, boolean sm_IA)
            throws InterruptedException {
        super(sm_nombre, sm_genero, sm_TieneVertebras);
        this.sm_IA = sm_IA;
        this.sm_NivelMutacion = 0;
        this.sm_TopeRadiacion = 0;
    }

    public boolean sm_Mutar() {
        return this.sm_IA;
    }

    public int sm_Generarnumero() {
        if (sm_Mutar()) {
            Random random = new Random();

            int tope = random.nextInt(201) + 800;
            this.sm_TopeRadiacion = tope;

            int nivel = random.nextInt(tope - 100 + 1) + 100;
            this.sm_NivelMutacion = nivel;

            return nivel;
        } else {
            this.sm_NivelMutacion = 0;
            this.sm_TopeRadiacion = 0;
            return 0;
        }
    }

    public void sm_MostrarMutacion(String sm_nombreMutado) throws InterruptedException {

        if (!sm_Mutar()) {
            System.out.println("Mutación cancelada: La IA no está activa.");
            return;
        }

        if (this.sm_NivelMutacion == 0 || this.sm_TopeRadiacion == 0) {
            sm_Generarnumero();
        }

        final int TOPE_MSV = this.sm_TopeRadiacion;
        final int NIVEL_FINAL = this.sm_NivelMutacion;

        String nombreClase = super.getClass().getSimpleName().replace("sm_", "");
        int nivelActual = 0;

        System.out.println("Ejemplo:");
        System.out.println("Mutación iniciada. Radiación Máxima del Tanque: " + TOPE_MSV + " mSv.");

        while (nivelActual < NIVEL_FINAL) {

            int incremento = 50;
            nivelActual += incremento;

            if (nivelActual > NIVEL_FINAL) {
                nivelActual = NIVEL_FINAL;
            }

            System.out.print("Mutación en proceso: ----------------- " + nivelActual + " de " + TOPE_MSV + " (mSv)\r");

            Thread.sleep(30);
        }

        System.out.println("\n--- MUTACIÓN FINALIZADA ---");
        System.out.println("Radiación absorbida: " + NIVEL_FINAL + " mSv.");
        System.out.println("...");

        System.out.println("------------- " + nombreClase);
        System.out.println("------------- " + sm_nombreMutado + "Sornoza");
    }

}