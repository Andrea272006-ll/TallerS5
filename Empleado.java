public class Empleado {
    private String nombre;
    private String apellidoP;
    private double salarioMensual;
/**Constructor**/
    public Empleado(String nombre, String apellidoP, double salarioMensual) {
        this.nombre = nombre;
        this.apellidoP = apellidoP;
        if (salarioMensual > 0) {
            this.salarioMensual = salarioMensual;
        } else {
            this.salarioMensual = 0.0;
        }
    }
/**Metodo get**/
    public String getNombre() {
        return nombre;
    }

    public String getApellidoP() {
        return apellidoP;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }/**Metodo set**/


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual > 0) {
            this.salarioMensual = salarioMensual;
        } else {
            System.out.println("No se puede asignar un salario negativo.");
        }
    }
    /**Calcula y devuelve el salario anual del empleado.**/
    public double obtenersalarioAnual() {
        return salarioMensual * 12;
    }
    /**
     * Aplica un aumento del 10% al salario mensual del empleado.
     */
    public void aplicaAumento() {
        salarioMensual *= 1.10;
    }

    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Apellido: " + apellidoP);
        System.out.printf("Salario Mensual: $%.2f%n", salarioMensual);
        System.out.printf("Salario Anual: $%.2f%n", obtenersalarioAnual());
        System.out.println("---------------------------");
    }
}

