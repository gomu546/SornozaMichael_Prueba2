package smApp.smServivo;

public abstract class sm_AnimalesVertebrados extends sm_Animales {
    protected boolean sm_TieneVertebras;

    public sm_AnimalesVertebrados(String ms_nombre, String ms_genero, boolean ms_TieneVertebras) {
        super(ms_nombre, ms_genero);
        this.sm_TieneVertebras = ms_TieneVertebras;
    }

    public abstract void ms_Saludar();

}
