import java.time.LocalDate;
import java.time.Period;

public class FrecuenciaCardiaca {
    // ====== Atributos ======
    private String primerNombre;
    private String apellido;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;

    // ====== Constructor ======
    public FrecuenciaCardiaca(String primerNombre, String apellido, int dia, int mes, int anio) {
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
    }

    // ====== Métodos establecer (setters) ======
    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDiaNacimiento(int dia) {
        this.diaNacimiento = dia;
    }

    public void setMesNacimiento(int mes) {
        this.mesNacimiento = mes;
    }

    public void setAnioNacimiento(int anio) {
        this.anioNacimiento = anio;
    }

    // ====== Métodos obtener (getters) ======
    public String getPrimerNombre() {
        return primerNombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getDiaNacimiento() {
        return diaNacimiento;
    }

    public int getMesNacimiento() {
        return mesNacimiento;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    // ====== Método para calcular la edad ======
    public int calcularEdad() {
        LocalDate hoy = LocalDate.now();
        LocalDate nacimiento = LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
        return Period.between(nacimiento, hoy).getYears();
    }

    // ====== Método para calcular la frecuencia cardiaca máxima ======
    public int frecuenciaCardiacaMaxima() {
        int edad = calcularEdad();
        return 220 - edad;
    }

    // ====== Método para calcular el rango esperado de frecuencia cardiaca ======
    public String rangoFrecuenciaEsperada() {
        int maxima = frecuenciaCardiacaMaxima();
        double min = maxima * 0.50;
        double max = maxima * 0.85;
        return String.format("%.1f - %.1f pulsos por minuto", min, max);
    }

    // ====== Método para mostrar toda la información ======
    public void mostrarInformacion() {
        System.out.println("\n===== INFORMACIÓN PERSONAL =====");
        System.out.println("Nombre: " + primerNombre + " " + apellido);
        System.out.println("Fecha de nacimiento: " + diaNacimiento + "/" + mesNacimiento + "/" + anioNacimiento);
        System.out.println("Edad: " + calcularEdad() + " años");
        System.out.println("Frecuencia cardíaca máxima: " + frecuenciaCardiacaMaxima() + " pulsos por minuto");
        System.out.println("Rango de frecuencia esperada: " + rangoFrecuenciaEsperada());
    }
}

