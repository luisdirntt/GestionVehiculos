package GestionVehiculos;

/**
 * Clase principal que ejecuta la aplicación del sistema de gestión.
 * Aquí se realiza la instanciación de objetos derivados y la prueba de herencia.
 */
public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("--- INICIANDO SISTEMA DE GESTIÓN DE VEHÍCULOS (V2 - HERENCIA) ---\n");

        // 1. Instanciación usando las nuevas clases derivadas
        Todoterreno miJeep = new Todoterreno("Jeep", "Liberty Sport 4x4", 2004, 150000.0);
        Compacto miYaris = new Compacto("Toyota", "Yaris Hatchback", 2014, 115800.0);

        // 2. Uso de los métodos de la clase base (heredados)
        System.out.println("Registrando viajes iniciales...");
        miJeep.registrarViaje(15.5);
        miYaris.registrarViaje(40.2);
        
        System.out.println("\n--- Estado de los vehículos antes de activar modos especiales ---");
        miJeep.mostrarDetalles();
        miYaris.mostrarDetalles();

        // 3. Uso de los métodos exclusivos de cada subclase
        System.out.println("\nActivando funciones especiales...");
        miJeep.activarCuatroPorCuatro();
        miYaris.activarModoEco();

        // 4. Comprobación de la sobrescritura de métodos (@Override)
        System.out.println("\n--- Estado final de los vehículos ---");
        miJeep.mostrarDetalles();
        miYaris.mostrarDetalles();
        
        System.out.println("--- FIN DE LA EJECUCIÓN ---");
    }
}