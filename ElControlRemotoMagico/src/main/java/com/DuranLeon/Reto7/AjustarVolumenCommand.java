public class AjustarVolumenCommand implements Command {
    private Musica musica;
    private String usuario;
    private int nuevoVolumen;
    private int volumenAnterior;
    
    public AjustarVolumenCommand(Musica musica, String usuario, int nuevoVolumen) {
        this.musica = musica;
        this.usuario = usuario;
        this.nuevoVolumen = nuevoVolumen;
        this.volumenAnterior = musica.getVolumen();
    }
    
    @Override
    public void ejecutar() {
        musica.ajustarVolumen(nuevoVolumen);
    }
    
    @Override
    public void deshacer() {
        musica.ajustarVolumen(volumenAnterior);
    }
    
    @Override
    public String getDescripcion() {
        return "Ajustar volumen" + nuevoVolumen + "% - " + musica.getUbicacion();
    }
    
    @Override
    public String getUsuario() {
        return usuario;
    }
}
