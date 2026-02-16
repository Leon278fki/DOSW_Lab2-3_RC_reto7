public class Luz {
    private String ubicacion;
    private boolean encendida;
    
    public Luz(String ubicacion) {
        this.ubicacion = ubicacion;
        this.encendida = false;
    }
    
    public void encender() {
        encendida = true;
        System.out.println("Luz de " + ubicacion + " encendida");
    }
    
    public void apagar() {
        encendida = false;
        System.out.println("Luz de " + ubicacion + " apagada");
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
}
