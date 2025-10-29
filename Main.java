import javax.swing.plaf.synth.SynthTextAreaUI;
import java.io.FileFilter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner encuentre= new Scanner(System.in);
        System.out.print(" Ingrese el numero de la pieza: ");
        String numerop= encuentre.nextLine();
        System.out.print(" Ingrese la descripcion de la pieza: ");
        String descripcionp= encuentre.nextLine();
        System.out.print(" Ingrese la cantidad de articulos: ");
        int cantidad = encuentre.nextInt();
        System.out.print(" Ingrese el precio de cada articulo:");
        double precio= encuentre.nextDouble();
        // Crear objeto de tipo Factura
        Factura factura1= new Factura(numerop, descripcionp, cantidad,precio);
        // Mostrar la información de la factura

        factura1.mostrarInformacion();
        encuentre.close();




    }}