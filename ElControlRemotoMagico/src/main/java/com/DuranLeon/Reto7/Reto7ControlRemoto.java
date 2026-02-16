import java.util.*;

public class Reto7ControlRemoto {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void ejecutar() {
        System.out.println("control remoto\n");
        
        Luz luzSala = new Luz("sala");
        Luz luzCocina = new Luz("cocina");
        Puerta puertaPrincipal = new Puerta("principal");
        Puerta puertaGaraje = new Puerta("garaje");
        Musica musicaSala = new Musica("sala");
        Persiana persianaVentana = new Persiana("ventana principal");
        
        ControlRemoto control = new ControlRemoto();
        
        System.out.print("Número de acciones a registrar: ");
        int numAcciones = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 1; i <= numAcciones; i++) {
            System.out.println("\nAcción " + i + "-");
            
            System.out.print("Usuario: ");
            String usuario = scanner.nextLine();
            
            mostrarMenuDispositivos();
            
            System.out.print("\nSeleccione: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            Command comando = null;
            
            switch (opcion) {
                case 1:
                    comando = new EncenderLuzCommand(luzSala, usuario);
                    break;
                case 2:
                    comando = new AbrirPuertaCommand(puertaPrincipal, usuario);
                    break;
                case 3:
                    comando = new ReproducirMusicaCommand(musicaSala, usuario);
                    break;
                case 4:
                    System.out.print("Ingrese valor (0-100): ");
                    int volumen = scanner.nextInt();
                    scanner.nextLine();
                    comando = new AjustarVolumenCommand(musicaSala, usuario, volumen);
                    break;
                case 5:
                    comando = new AbrirPersianaCommand(persianaVentana, usuario);
                    break;
                default:
                    System.out.println("Opción inválida");
                    i--;
                    continue;
            }
            
            if (comando != null) {
                control.ejecutarComando(comando);
                
                System.out.print("\nDeshacer acción? (si/no): ");
                String deshacer = scanner.nextLine();
                if (deshacer.equalsIgnoreCase("si")) {
                    control.deshacerComando(control.getTotalAcciones() - 1);
                }
            }
        }
        
        control.mostrarHistorial();
        control.mostrarResumenPorUsuario();
        control.mostrarQuienDesconfiguró();
    }
    
    private static void mostrarMenuDispositivos() {
        System.out.println("\nSeleccione:");
        System.out.println("1. Encender luz 2. Abrir puerta 3. Reproducir música 4. Ajustar volumen");
        System.out.println("1");
    }
    
    public static void main(String[] args) {
        ejecutar();
    }
}
