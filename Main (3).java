import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // ====== Solicitar datos al usuario ======
        System.out.print("Ingrese su primer nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese su apellido: ");
        String apellido = entrada.nextLine();

        System.out.print("Ingrese su día de nacimiento (1-31): ");
        int dia = entrada.nextInt();

        System.out.print("Ingrese su mes de nacimiento (1-12): ");
        int mes = entrada.nextInt();

        System.out.print("Ingrese su año de nacimiento (por ejemplo, 2000): ");
        int anio = entrada.nextInt();

        // ====== Crear objeto ======
        FrecuenciaCardiaca persona = new FrecuenciaCardiaca(nombre, apellido, dia, mes, anio);

        // ====== Mostrar información usando el método ======
        persona.mostrarInformacion();


    }
}