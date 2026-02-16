public class Musica {
    private String ubicacion;
    private boolean reproduciendo;
    private int volumen;
    
    public Musica(String ubicacion) {
        this.ubicacion = ubicacion;
        this.reproduciendo = false;
        this.volumen = 50;
    }
    
    public void reproducir() {
        reproduciendo = true;
        System.out.println("Música" + ubicacion + " reproduciendo");
    }
    
    public void detener() {
        reproduciendo = false;
        System.out.println("Música" + ubicacion + " detenida");
    }
    
    public void ajustarVolumen(int nuevoVolumen) {
        volumen = nuevoVolumen;
        System.out.println("Volumen" + ubicacion + " ajustado" + volumen + "%");
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public int getVolumen() {
        return volumen;
    }
}
