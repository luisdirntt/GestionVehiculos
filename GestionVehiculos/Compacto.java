package GestionVehiculos;

/**
 * Clase derivada que representa un vehículo compacto enfocado en el ahorro de combustible.
 * Hereda de la clase base Vehiculo.
 */
public class Compacto extends Vehiculo {
    
    // Atributo exclusivo para la eficiencia de combustible
    private boolean modoEcoActivado;

    /**
     * Constructor de la clase Compacto.
     * Llama al constructor padre para inicializar los datos básicos.
     */
    public Compacto(String marca, String modelo, int anio, double kilometraje) {
        super(marca, modelo, anio, kilometraje);
        // Inicia con el modo Eco desactivado por defecto
        this.modoEcoActivado = false;
    }

    /**
     * Método exclusivo para activar el ahorro de combustible.
     */
    public void activarModoEco() {
        this.modoEcoActivado = true;
        System.out.println("Modo ECO activado. Optimizando el consumo de gasolina para el trayecto.");
    }

    /**
     * Sobrescritura del método mostrarDetalles.
     */
    @Override
    public void mostrarDetalles() {
        // Imprime los datos del padre
        super.mostrarDetalles();
        // Imprime el dato exclusivo del hijo
        System.out.println("Modo ECO: " + (this.modoEcoActivado ? "Activado" : "Desactivado"));
        System.out.println("-----------------------------");
    }
}