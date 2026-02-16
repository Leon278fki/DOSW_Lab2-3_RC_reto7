public interface Command {
    void ejecutar();
    void deshacer();
    String getDescripcion();
    String getUsuario();
}
