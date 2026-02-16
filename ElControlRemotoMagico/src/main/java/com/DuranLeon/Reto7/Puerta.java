public class Puerta {
    private String ubicacion;
    private boolean abierta;
    
    public Puerta(String ubicacion) {
        this.ubicacion = ubicacion;
        this.abierta = false;
    }
    
    public void abrir() {
        abierta = true;
        System.out.println("Puerta" + ubicacion + " abierta");
    }
    
    public void cerrar() {
        abierta = false;
        System.out.println("Puerta" + ubicacion + " cerrada");
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
}
