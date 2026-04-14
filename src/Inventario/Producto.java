package Inventario;

public class Producto {

    //atributos
   private String nombre;
   private int stock;
   private String fecha;

   //constructor

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
        this.fecha = "Sin registro";
    }
    //getters y setters 
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

//método para actualizar stock    
     
public void actualizarStock(int cantidad, String tipo) {
    if (tipo.equalsIgnoreCase("salida")) {
        this.stock -= cantidad;
    } else {
        this.stock += cantidad;
    }
}
}
