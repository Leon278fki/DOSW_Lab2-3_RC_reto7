public class ReproducirMusicaCommand implements Command {
    private Musica musica;
    private String usuario;
    
    public ReproducirMusicaCommand(Musica musica, String usuario) {
        this.musica = musica;
        this.usuario = usuario;
    }
    
    @Override
    public void ejecutar() {
        musica.reproducir();
    }
    
    @Override
    public void deshacer() {
        musica.detener();
    }
    
    @Override
    public String getDescripcion() {
        return "Reproducir música - " + musica.getUbicacion();
    }
    
    @Override
    public String getUsuario() {
        return usuario;
    }
}
