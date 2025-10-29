import java.util.Scanner;
/**
 * Clase principal que prueba las funcionalidades de la clase Empleado.
 * Permite ingresar los datos de dos empleados, mostrar sus salarios anuales,
 * aplicar un aumento del 10% y volver a mostrar los resultados.
 */
public class Main {
    public static void main(String[] args) {
        Scanner empl = new Scanner(System.in);

        // Datos del primer empleado
        System.out.print("Ingrese su nombre: ");
        String nombre = empl.nextLine();
        System.out.print("Ingrese su Apellido Paterno: ");
        String apellidoP = empl.nextLine();
        System.out.print("Ingrese su Salario Mensual: ");
        double sueldoP = empl.nextDouble();
        empl.nextLine(); // Limpiar

        // Datos del segundo empleado
        System.out.print("Ingrese su nombre: ");
        String nombre2 = empl.nextLine();
        System.out.print("Ingrese su Apellido Paterno: ");
        String apellidoP2 = empl.nextLine();
        System.out.print("Ingrese su Salario Mensual: ");
        double sueldoP2 = empl.nextDouble();

        // Crear objetos Empleado
        Empleado empleado1 = new Empleado(nombre, apellidoP, sueldoP);
        Empleado empleado2 = new Empleado(nombre2, apellidoP2, sueldoP2);

        System.out.println("\n--- Salarios anuales antes del aumento ---");
        empleado1.mostrarInformacion();
        empleado2.mostrarInformacion();

        // Aplicar aumento
        empleado1.aplicaAumento();
        empleado2.aplicaAumento();

        System.out.println("\n--- Salarios anuales después del aumento ---");
        empleado1.mostrarInformacion();
        empleado2.mostrarInformacion();

        empl.close();
    }
}
