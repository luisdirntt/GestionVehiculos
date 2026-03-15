package GestionVehiculos;

/**
 * Clase derivada que representa un vehículo todoterreno.
 * Hereda de la clase base Vehiculo.
 */
public class Todoterreno extends Vehiculo {
    
    // Atributo exclusivo de esta subclase
    private boolean traccion4x4Activada;

    /**
     * Constructor de la clase Todoterreno.
     * Usa 'super' para llamar al constructor de la clase padre.
     */
    public Todoterreno(String marca, String modelo, int anio, double kilometraje) {
        // Llamada al constructor de la clase base (Vehiculo)
        super(marca, modelo, anio, kilometraje);
        // Por defecto, la tracción 4x4 está desactivada al crear el vehículo
        this.traccion4x4Activada = false;
    }

    /**
     * Método exclusivo de esta subclase para activar la tracción.
     */
    public void activarCuatroPorCuatro() {
        this.traccion4x4Activada = true;
        System.out.println("Tracción 4x4 activada para el terreno difícil.");
    }

    /**
     * Sobrescritura del método mostrarDetalles de la clase base.
     * Usamos @Override para indicar que estamos modificando el comportamiento heredado.
     */
    @Override
    public void mostrarDetalles() {
        // Reutilizamos el código del padre llamando a su método
        super.mostrarDetalles();
        // Agregamos la información exclusiva de esta subclase
        System.out.println("Tracción 4x4: " + (this.traccion4x4Activada ? "Activada" : "Desactivada"));
        System.out.println("-----------------------------");
    }
}