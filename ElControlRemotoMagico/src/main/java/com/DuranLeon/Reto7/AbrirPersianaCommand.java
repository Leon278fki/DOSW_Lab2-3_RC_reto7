public class AbrirPersianaCommand implements Command {
    private Persiana persiana;
    private String usuario;
    
    public AbrirPersianaCommand(Persiana persiana, String usuario) {
        this.persiana = persiana;
        this.usuario = usuario;
    }
    
    @Override
    public void ejecutar() {
        persiana.abrir();
    }
    
    @Override
    public void deshacer() {
        persiana.cerrar();
    }
    
    @Override
    public String getDescripcion() {
        return "Abrir persiana - " + persiana.getUbicacion();
    }
    
    @Override
    public String getUsuario() {
        return usuario;
    }
}
