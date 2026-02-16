import java.util.*;
import java.util.stream.Collectors;

public class ControlRemoto {
    private List<Command> historial;
    
    public ControlRemoto() {
        this.historial = new ArrayList<>();
    }
    
    public void ejecutarComando(Command comando) {
        comando.ejecutar();
        historial.add(comando);
    }
    
    public void deshacerComando(int indice) {
        if (indice >= 0 && indice < historial.size()) {
            Command comando = historial.get(indice);
            comando.deshacer();
            System.out.println("Comando deshecho: " + comando.getDescripcion());
        } else {
            System.out.println("Índice inválido");
        }
    }
    
    public void mostrarHistorial() {
        System.out.println("\nLas acciones realizadas son:");
        if (historial.isEmpty()) {
            System.out.println("No hay acciones registradas");
            return;
        }
        
        historial.stream()
                .map(cmd -> String.format("%d. %s (Usuario: %s)", 
                        historial.indexOf(cmd) + 1, 
                        cmd.getDescripcion(), 
                        cmd.getUsuario()))
                .forEach(System.out::println);
    }
    
    public void mostrarResumenPorUsuario() {
        System.out.println("\nresumen de usuario");
        
        Map<String, Long> comandosPorUsuario = historial.stream()
                .collect(Collectors.groupingBy(
                        Command::getUsuario, 
                        Collectors.counting()
                ));
        
        comandosPorUsuario.forEach((usuario, cantidad) -> 
                System.out.println(usuario + ": " + cantidad + " acciones"));
    }
    
    public void mostrarQuienDesconfiguró() {
        System.out.println("\ninvestigando responsable");
        
        Map<String, List<String>> accionesPorUsuario = historial.stream()
                .collect(Collectors.groupingBy(
                        Command::getUsuario,
                        Collectors.mapping(Command::getDescripcion, Collectors.toList())
                ));
        
        accionesPorUsuario.forEach((usuario, acciones) -> {
            System.out.println("\n" + usuario + " realizó " + acciones.size() + " acciones:");
            acciones.forEach(accion -> System.out.println("  - " + accion));
        });
        
        historial.stream()
                .collect(Collectors.groupingBy(
                        Command::getUsuario, 
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(entry -> 
                        System.out.println("\nSe detecta que " + entry.getKey() + 
                                " realizó " + entry.getValue() + 
                                " acciones que alteraron la configuración."));
    }
    
    public int getTotalAcciones() {
        return historial.size();
    }
}
