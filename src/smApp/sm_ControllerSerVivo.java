package smApp;

import smApp.smUsuario.sm_Biologo;
import smApp.smServivo.sm_Proterozoico.*;
import smApp.smServivo.sm_Fanerozoico.sm_Mutacion.sm_TanqueDeMutacion;
import smApp.smServivo.sm_Fanerozoico.sm_Agnathans;
import java.util.Scanner;

public class sm_ControllerSerVivo {
    private static final String USUARIO_ADMIN = "rusoadmin";
    private static final int CONTRASENA_ADMIN = 1234;

    private static sm_Agnathans agnathanInstanciado = null;

    public static void main(String[] args) {
        iniciarLogin();
    }

    public static void iniciarLogin() {
        sm_Biologo biologoAdmin = new sm_Biologo(USUARIO_ADMIN, CONTRASENA_ADMIN);
        Scanner scanner = new Scanner(System.in);
        boolean logueado = false;

        while (!logueado) {
            System.out.println("\n--- Sistema de Acceso Biólogo Admin ---");
            System.out.print("Ingrese su usuario: ");
            String usuarioIngresado = scanner.nextLine();

            if (!usuarioIngresado.equals(USUARIO_ADMIN)) {
                System.out.println("ERROR: Acceso denegado. Solo se permite el usuario " + USUARIO_ADMIN + ".");
                continue;
            }

            System.out.print("Ingrese su contraseña (número): ");
            if (!scanner.hasNextInt()) {
                System.out.println("ERROR: La contraseña debe ser un número.");
                scanner.nextLine();
                continue;
            }
            int contrasenaIngresada = scanner.nextInt();
            scanner.nextLine();

            if (biologoAdmin.verificarContraseña(contrasenaIngresada)) {
                System.out.println("\n¡Bienvenido/a, " + biologoAdmin.getSm_usuario() + "! Acceso concedido.");
                logueado = true;
                mostrarMenu(scanner);
            } else {
                System.out.println("ERROR: Contraseña incorrecta.");
            }
        }
        scanner.close();
    }

    public static void mostrarMenu(Scanner scanner) {
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n=======================");
            System.out.println("  MENÚ PRINCIPAL (Admin)");
            System.out.println("=======================");
            System.out.println("1. Mostrar Árbol Filogenético (Carga)");
            System.out.println("2. Ejecutar Saludo de Agnathans");
            System.out.println("3. Iniciar Tanque de Mutación");
            System.out.println("4. Mostrar Nombre de Instancia Agnathans");
            System.out.println("5. Salir del Sistema");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                try {
                    switch (opcion) {
                        case 1:
                            mostrarArbolFilogenetico();
                            break;
                        case 2:
                            ejecutarSaludoAgnathans();
                            break;
                        case 3:
                            iniciarMutacion(scanner);
                            break;
                        case 4:
                            mostrarNombreAgnathans();
                            break;
                        case 5:
                            System.out.println("Cerrando sesión. ¡Hasta pronto!");
                            break;
                        default:
                            System.out.println("Opción no válida. Intente de nuevo.");
                    }
                } catch (InterruptedException e) {
                    System.err.println("El proceso de animación fue interrumpido.");
                    Thread.currentThread().interrupt();
                } catch (IllegalArgumentException e) {
                    System.err.println("Error de Instanciación: " + e.getMessage());
                }
            } else {
                System.out.println("Entrada no válida. Por favor ingrese un número.");
                scanner.nextLine();
            }
        }
    }

    public static void mostrarArbolFilogenetico() throws InterruptedException {
        System.out.println("\n--- 1. GENERANDO ÁRBOL FILOGENÉTICO ---");

        new sm_Gnathostomata("Gnathostomata", "hombre", true);

        new sm_Osteichthyes("Osteichthyes", "hombre", true);

        new sm_Sarcopterygli("Sarcopterygli", "hombre", true);

        new sm_Tetrapoda("Tetrapoda", "hombre", true);
    }

    public static void ejecutarSaludoAgnathans() throws InterruptedException {
        System.out.println("\n--- 2. EJECUTANDO SALUDO AGNAHTANS ---");

        if (agnathanInstanciado == null) {
            agnathanInstanciado = new sm_Agnathans("Agnathans", "hombre", true);
        }

        agnathanInstanciado.ms_Saludar();
    }

    public static void iniciarMutacion(Scanner scanner) throws InterruptedException {
        System.out.println("\n--- 3. INICIANDO TANQUE DE MUTACIÓN ---");

        sm_TanqueDeMutacion tanque = new sm_TanqueDeMutacion("TanqueDeMutacion", "hombre", true, true);

        tanque.sm_Generarnumero();

        tanque.sm_MostrarMutacion("Agnathans");
    }

    public static void mostrarNombreAgnathans() throws InterruptedException {
        System.out.println("\n--- 4. NOMBRE DE INSTANCIA AGNAHTANS ---");

        if (agnathanInstanciado == null) {

            agnathanInstanciado = new sm_Agnathans("Agnathans", "hombre", true);
        }

        System.out.println("El nombre de la instancia Agnathans (sm_nombre) es: " + agnathanInstanciado.getSm_nombre());
    }

}
