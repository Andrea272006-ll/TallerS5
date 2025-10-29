import java.time.LocalDate;
import java.time.Period;

public class PerfilMedico {
    private String primerNombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;
    private double alturaCm;
    private double pesoKg;

    // ====== Constructor ======
    public PerfilMedico(String primerNombre, String apellido, String sexo,
                        int dia, int mes, int anio, double alturaCm, double pesoKg) {
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
        this.alturaCm = alturaCm;
        this.pesoKg = pesoKg;
    }

    // ====== Métodos establecer (setters) ======
    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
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

    public void setAlturaCm(double alturaCm) {
        this.alturaCm = alturaCm;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    // ====== Métodos obtener (getters) ======
    public String getPrimerNombre() {
        return primerNombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getSexo() {
        return sexo;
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

    public double getAlturaCm() {
        return alturaCm;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    // ====== Calcular edad ======
    public int calcularEdad() {
        LocalDate hoy = LocalDate.now();
        LocalDate nacimiento = LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
        return Period.between(nacimiento, hoy).getYears();
    }

    // ====== Calcular frecuencia cardíaca máxima ======
    public int frecuenciaCardiacaMaxima() {
        return 220 - calcularEdad();
    }

    // ====== Calcular rango de frecuencia esperada ======
    public String rangoFrecuenciaEsperada() {
        int maxima = frecuenciaCardiacaMaxima();
        double min = maxima * 0.50;
        double max = maxima * 0.85;
        return String.format("%.1f - %.1f pulsos por minuto", min, max);
    }

    // ====== Calcular Índice de Masa Corporal (BMI) ======
    public double calcularBMI() {
        double alturaMetros = alturaCm / 100.0;
        return pesoKg / (alturaMetros * alturaMetros);
    }

    // ====== Mostrar toda la información ======
    public void mostrarInformacion() {
        System.out.println("\n===== PERFIL MÉDICO =====");
        System.out.println("Nombre: " + primerNombre + " " + apellido);
        System.out.println("Sexo: " + sexo);
        System.out.println("Fecha de nacimiento: " + diaNacimiento + "/" + mesNacimiento + "/" + anioNacimiento);
        System.out.println("Altura: " + alturaCm + " cm");
        System.out.println("Peso: " + pesoKg + " kg");

        System.out.println("\n===== DATOS DE SALUD =====");
        System.out.println("Edad: " + calcularEdad() + " años");
        System.out.println("Frecuencia cardíaca máxima: " + frecuenciaCardiacaMaxima() + " pulsos por minuto");
        System.out.println("Rango de frecuencia esperada: " + rangoFrecuenciaEsperada());

        double bmi = calcularBMI();
        System.out.printf("Índice de Masa Corporal (BMI): %.2f\n", bmi);

        System.out.println("\n===== TABLA DE VALORES DE BMI =====");
        System.out.println("Bajo peso: menos de 18.5");
        System.out.println("Normal: entre 18.5 y 24.9");
        System.out.println("Sobrepeso: entre 25 y 29.9");
        System.out.println("Obeso: 30 o más");

        // Mostrar categoría según BMI
        System.out.print("\nCategoría actual: ");
        if (bmi < 18.5)
            System.out.println("Bajo peso");
        else if (bmi < 25)
            System.out.println("Normal");
        else if (bmi < 30)
            System.out.println("Sobrepeso");
        else
            System.out.println("Obeso");
    }
}
