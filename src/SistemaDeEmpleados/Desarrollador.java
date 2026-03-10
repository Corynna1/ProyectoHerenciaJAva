/**
 * Segunda clase derivada.
 * Introduce el atributo único 'lenguajeDominante'.
 */
public class Desarrollador extends Empleado {
    private String lenguajeDominante;

    public Desarrollador(String nombre, double salarioBase, String lenguajeDominante) {
        super(nombre, salarioBase); // Reutiliza el constructor de Empleado
        this.lenguajeDominante = lenguajeDominante;
    }

    // Sobrescritura personalizada
    @Override
    public void mostrarDetalles() {
        System.out.println("Desarrollador: " + nombre + 
                           " | Especialidad: " + lenguajeDominante + 
                           " | Salario: $" + salarioBase);
    }

    // Método exclusivo de esta subclase
    public void escribirCodigo() {
        System.out.println(nombre + " está programando en " + lenguajeDominante + "...");
    }
}