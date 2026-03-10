/**
 * Clase derivada que extiende de Empleado.
 * Incluye un atributo único: bono.
 */
public class Gerente extends Empleado {
    private double bono;

    public Gerente(String nombre, double salarioBase, double bono) {
        // Llamada al constructor de la clase base
        super(nombre, salarioBase);
        this.bono = bono;
    }

    // Sobrescritura de método (Polimorfismo)
    @Override
    public void mostrarDetalles() {
        System.out.println("Gerente: " + nombre + 
                           " | Salario Total: $" + (salarioBase + bono) + 
                           " (Incluye bono de $" + bono + ")");
    }

    // Método exclusivo de la subclase
    public void organizarReunion() {
        System.out.println(nombre + " está programando una reunión con el equipo.");
    }
}