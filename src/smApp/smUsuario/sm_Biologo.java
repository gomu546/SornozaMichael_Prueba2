package smApp.smUsuario;

public class sm_Biologo {
    private String sm_usuario;
    private int sm_contraseña;

    public sm_Biologo(String sm_usuario, int sm_contraseña) {
        this.sm_usuario = sm_usuario;
        this.sm_contraseña = sm_contraseña;
    }

    public String getSm_usuario() {
        return sm_usuario;
    }

    public int getSm_contraseña() {
        return sm_contraseña;
    }

    public boolean verificarContraseña(int contrasenaIngresada) {
        return this.sm_contraseña == contrasenaIngresada;
    }

}
