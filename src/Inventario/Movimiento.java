package Inventario;

public class Movimiento {

    //atributos
    private int cant;
    private String tipo;
    private Producto producto;
    private String fecha;

//constructor

public Movimiento(int cant, String tipo, Producto producto, String fecha) {
        this.cant = cant;
        this.tipo = tipo;
        this.producto = producto;
        this.fecha = fecha;
    }

//getters y setters

public int getCant() {
    return cant;
}



public void setCant(int cant) {
    this.cant = cant;
}



public String getTipo() {
    return tipo;
}



public void setTipo(String tipo) {
    this.tipo = tipo;
}



public Producto getProducto() {
    return producto;
}



public void setProducto(Producto producto) {
    this.producto = producto;
}



public String getFecha() {
    return fecha;
}



public void setFecha(String fecha) {
    this.fecha = fecha;
}

}
