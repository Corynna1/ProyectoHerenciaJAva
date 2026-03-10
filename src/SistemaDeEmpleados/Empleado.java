/*
 * Clase base que representa a un Empleado genérico.
 * Demuestra los atributos y métodos que serán heredados.
 */
public class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método que será sobrescrito (Override)
    public void mostrarDetalles() {
        System.out.println("Empleado: " + nombre + " | Salario Base: $" + salarioBase);
    }
}