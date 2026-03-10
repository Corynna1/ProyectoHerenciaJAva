

public class Principal {
    public static void main(String[] args) {
        // Creamos instancias de diferentes tipos
        Empleado emp = new Empleado("Corynna Hernandez", 2500);
        Gerente ger = new Gerente("Sara Gonzalez", 4000, 1500);
        Desarrollador dev = new Desarrollador("Damian Gonzalez", 3500, "Java");

        // Guardamos todos en un arreglo de la clase BASE
        Empleado[] equipo = {emp, ger, dev};

        System.out.println("=== REPORTE DE NÓMINA ===");
        
        for (Empleado e : equipo) {
            // Java detecta automáticamente qué 'mostrarDetalles' ejecutar
            e.mostrarDetalles();
        }

        System.out.println("\n--- Acciones Específicas ---");
        
        // Llamada a métodos exclusivos (requiere verificar el tipo de objeto)
        ger.organizarReunion();
        dev.escribirCodigo();
    }
}