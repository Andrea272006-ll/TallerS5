import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner f= new Scanner(System.in);
        // Pedir día al usuario
        System.out.print(" Ingrese el dia: ");
        int dia = f.nextInt();
        // Pedir mes al usuario
        System.out.print(" Ingrese el mes: ");
        int mes= f.nextInt();
        // Pedir año al usuario
        System.out.print(" Ingrese el año: ");
        int anio= f.nextInt();
        // Crear objeto Fecha
        Fecha pruebaFecha= new Fecha(dia, mes, anio);
        pruebaFecha.mostrarFecha();
        //Cambiar valores
        System.out.print("Ingrese un nuevo mes: ");
        int nuevoMes=f.nextInt();
        pruebaFecha.setMes(nuevoMes);
        pruebaFecha.mostrarFecha();
        System.out.print("Ingrese un nuevo dia: ");
        int nuevoDia=f.nextInt();
        pruebaFecha.setDia(nuevoDia);
        pruebaFecha.mostrarFecha();
        System.out.print("Ingrese un nuevo año: ");
        int nuevoAnio = f.nextInt();
        pruebaFecha.setAnio(nuevoAnio);
        pruebaFecha.mostrarFecha();
        f.close();
    }
}