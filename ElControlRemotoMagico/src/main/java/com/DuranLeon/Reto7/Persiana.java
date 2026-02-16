public class Persiana {
    private String ubicacion;
    private int posicion;
    
    public Persiana(String ubicacion) {
        this.ubicacion = ubicacion;
        this.posicion = 0;
    }
    
    public void abrir() {
        posicion = 100;
        System.out.println("Persiana" + ubicacion + " abierta");
    }
    
    public void cerrar() {
        posicion = 0;
        System.out.println("Persiana" + ubicacion + " cerrada");
    }
    
    public void ajustarPosicion(int nuevaPosicion) {
        posicion = nuevaPosicion;
        System.out.println("Persiana" + ubicacion + " ajustada" + posicion + "%");
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public int getPosicion() {
        return posicion;
    }
}
