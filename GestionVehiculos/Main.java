package GestionVehiculos;

/**
 * Clase principal que ejecuta la aplicación del sistema de gestión.
 * Aquí se realiza la instanciación de objetos y la prueba de sus métodos.
 */
public class Main {
    
    /**
     * Método principal (Entry point) de la aplicación Java.
     * @param args Argumentos de la línea de comandos (no se utilizan en esta práctica).
     */
    public static void main(String[] args) {
        
        System.out.println("--- INICIANDO SISTEMA DE GESTIÓN DE VEHÍCULOS ---\n");

        // 1. Instanciación del primer objeto usando el constructor
        // Creamos un vehículo asignando sus atributos iniciales.
        Vehiculo vehiculo1 = new Vehiculo("Jeep", "Liberty Sport 4x4", 2004, 150000.0);
        
        // 2. Instanciación de un segundo objeto independiente
        Vehiculo vehiculo2 = new Vehiculo("Toyota", "Yaris Hatchback", 2014, 115800.0);

        // 3. Uso de los métodos para mostrar el estado inicial
        System.out.println("Estado inicial de los vehículos:");
        vehiculo1.mostrarDetalles();
        vehiculo2.mostrarDetalles();

        // 4. Modificación del estado usando el método de comportamiento
        // Simulamos un viaje largo para el primer vehículo.
        System.out.println("\nRegistrando viaje de 970 km para el vehículo 1...");
        vehiculo1.registrarViaje(970.0);
        
        // Comprobamos que el kilometraje se actualizó correctamente
        System.out.println("\nActualización del sistema:");
        vehiculo1.mostrarDetalles();
        
        System.out.println("--- FIN DE LA EJECUCIÓN ---");
    }
}