public class Factura {
   /** * Clase Factura
    * Representa una factura de una ferretería, con los datos del producto,
    * su cantidad, precio y el cálculo del monto total.**/
   // Atributos (variables de instancia)//
    private String numerop;
    private String descipcionp;
    private int cantidad;
    private double precio;
    /**Constructor**/

    public Factura(String numerop, String descipcionp, int cantidad, double precio) {
        this.numerop = numerop;
        this.descipcionp = descipcionp;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    /** Metodo Get**/
    public String getNumerop() {
        return numerop;
    }

    public String getDescipcionp() {
        return descipcionp;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }
    /** Metodo set */
    public void setNumerop(String numerop) {
        this.numerop = numerop;
    }

    public void setDescipcionp(String descipcionp) {
        this.descipcionp = descipcionp;
    }
/**Establece la cantidad (si es negativa, se guarda como 0)**/
    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            this.cantidad = 0;

        }
    }
/**
 Establece el precio (si es negativo, se guarda como 0.0)**/
    public void setPrecio(double precio){
        if ( precio >0) {
            this.precio = precio;
        } else {
            this.precio= 0.0;
        }
    }
    /** Calcula el monto total de la factura**/
    public double obtenerMontoFactura(){
        return  cantidad * precio;
    }
    /**Muestra en pantalla toda la información de la factura**/
    public void mostrarInformacion(){
        System.out.println("\n--- Datos de la factura ---");
        System.out.println("Numero de Pieza: "+ numerop);
        System.out.println("Descripcion: "+ descipcionp);
        System.out.println("Cantidad: "+ cantidad);
        System.out.println("Precio por articulo: "+ precio);
        System.out.println("Monto total:$ "+ obtenerMontoFactura());


    }

}
