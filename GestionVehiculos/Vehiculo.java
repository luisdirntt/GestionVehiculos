package GestionVehiculos;

/**
 * Clase que representa la entidad Vehiculo en el sistema.
 * Aplica los principios de Abstracción y Encapsulamiento de la POO.
 */
public class Vehiculo {
    
    // Atributos privados para garantizar el encapsulamiento y proteger el estado del objeto.
    private String marca;
    private String modelo;
    private int anio;
    private double kilometraje;

    /**
     * Constructor parametrizado.
     * Inicializa un nuevo objeto Vehiculo con los valores proporcionados.
     */
    public Vehiculo(String marca, String modelo, int anio, double kilometraje) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = kilometraje;
    }

    /**
     * Método para registrar la distancia recorrida.
     * Incluye una validación lógica para evitar el registro de distancias negativas.
     */
    public void registrarViaje(double kilometrosRecorridos) {
        if (kilometrosRecorridos > 0) {
            this.kilometraje += kilometrosRecorridos;
            System.out.println("Viaje registrado exitosamente. Nuevo kilometraje: " + this.kilometraje + " km");
        } else {
            System.out.println("Error: La distancia ingresada debe ser mayor a cero.");
        }
    }

    /**
     * Método para mostrar en consola el estado actual de los atributos del objeto.
     */
    public void mostrarDetalles() {
        System.out.println("--- Detalles del Vehículo ---");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Año: " + this.anio);
        System.out.println("Kilometraje: " + this.kilometraje + " km");
        System.out.println("-----------------------------");
    }
}