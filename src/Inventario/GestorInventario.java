package Inventario;

import java.util.ArrayList;
import java.util.Scanner;


public class GestorInventario {
    //atributos
    private Admin admin;
    private ArrayList<Producto> productos;
    private ArrayList<Movimiento> movimientos;
    private Scanner sc;

//constructor

public GestorInventario(Admin admin) {
        this.admin = new Admin("Danna Salas");
        this.productos = new ArrayList<>();
        this.movimientos = new ArrayList<>();
        this.sc = new Scanner(System.in);


 // Productos iniciales de ejemplo
        this.productos.add(new Producto("Computadores", 60));
        this.productos.add(new Producto("Celulares", 150));
        this.productos.add(new Producto("Tablets", 80));
        this.productos.add(new Producto("Accesorios", 200));
    }
//método para iniciar el sistema    
    
public void start(){
    int opcion=0;
    System.out.println("Bienvenido al sistema de inventario, admin: "+admin.getNombre() );
    System.out.println("-----SISTEMA DE INVENTARIO-----");

 do {
    mostrarMenu();
  System.out.println(" Seleccione una opción: _");
    opcion = sc.nextInt();
    sc.nextLine();

       switch(opcion){
            case 1:
                registrarEntrada();
                break;
            case 2:
                registrarSalida();
                break;
            case 3:
                verEstadoInventario();
                break;
            case 4:
                verHistorialMovimientos();
                break;
            case 0:
                System.out.println("Saliendo del sistema");
                break;
            default:
                System.out.println("Opción no válida, intente de nuevo.");
        }
 } while(opcion != 0);

}   
private void mostrarMenu() {
    System.out.println("\n--- SISTEMA DE INVENTARIO ---");
    System.out.println("1. Registrar Entrada de Producto");
    System.out.println("2. Registrar Salida de Producto");
    System.out.println("3. Ver Estado del Inventario");
    System.out.println("4. Ver Historial de Movimientos");
    System.out.println("0. Salir");

}

private void mostrarProductos(){
    System.out.println("== Productos Disponibles ==");
    for (int i=0; i<productos.size(); i++){
        System.out.println((i+1)+". "+productos.get(i).getNombre()+
                " (Stock: "+productos.get(i).getStock()+")");
    }
}
private void registrarEntrada() {
if(productos.isEmpty()){
    System.out.println("No hay productos disponibles para registrar entrada.");
    return;
}
mostrarProductos();
System.out.println("Seleccione el número del producto: _");
int indiceProducto = sc.nextInt() - 1;
if (indiceProducto < 0 || indiceProducto >= productos.size()) {
    System.out.println("Número de producto no válido.");
    return;

}
Producto producto = productos.get(indiceProducto);
System.out.println("Ingrese la cantidad de entrada: _");
int cantidad = sc.nextInt();
sc.nextLine();

System.out.println("Ingrese la fecha de entrada (dd-MM-yyyy): _");
String fecha = sc.nextLine();

producto.actualizarStock(cantidad, "entrada");
producto.setFecha(fecha);
Movimiento movimiento = new Movimiento(cantidad, "entrada", producto, fecha);
movimientos.add(movimiento);

System.out.println("Entrada registrada exitosamente para " + producto.getNombre() + ". Stock actual: " + producto.getStock());

}
public void registrarSalida(){
if(productos.isEmpty()){
    System.out.println("No hay productos disponibles para registrar salida.");
    return;
}
mostrarProductos();
System.out.println("Seleccione el número del producto: _");
int indiceProducto = sc.nextInt() - 1;
sc.nextLine();
if (indiceProducto < 0 || indiceProducto >= productos.size()) {
    System.out.println("Número de producto no válido.");
    return;
}
Producto producto = productos.get(indiceProducto);
System.out.println("Ingrese la cantidad de salida: _");
int cantidad = sc.nextInt();
sc.nextLine();

System.out.println("Ingrese la fecha de salida (dd-MM-yyyy): _");
String fecha = sc.nextLine();

//validar stock suficiente
if (cantidad > producto.getStock()) {
    System.out.println("No hay suficiente stock para esta salida. Stock actual: " + producto.getStock()+". Salida no registrada.");
    return;
}
producto.actualizarStock(cantidad, "salida");
Movimiento movimiento = new Movimiento(cantidad, "salida", producto, fecha);
movimientos.add(movimiento);

System.out.println("Salida registrada exitosamente para " + producto.getNombre() + ". Stock actual: " + producto.getStock());
}
private void verEstadoInventario() {
if(productos.isEmpty()){
    System.out.println("No hay productos registrados.");
    return;

}
System.out.println("== Estado de Inventario ==");
System.out.println(" Administrador: "+admin.getNombre());
System.out.println("-----------------------------");

for(Producto producto : productos){
    System.out.println("Producto: "+producto.getNombre());
    System.out.println("Stock actual: "+producto.getStock());
    System.out.println("Fecha:"+producto.getFecha());
    System.out.println("-----------------------------");


}}
private void verHistorialMovimientos() {
if(movimientos.isEmpty()){
    System.out.println("No hay movimientos registrados.");
    return;
}
System.out.println("== Historial de Movimientos ==");
System.out.println(" Administrador: "+admin.getNombre());
System.out.println("-----------------------------");

for(Movimiento movimiento : movimientos){
    System.out.println("Producto: "+movimiento.getProducto().getNombre());
    System.out.println("Tipo: "+movimiento.getTipo());
    System.out.println("Cantidad: "+movimiento.getCant());
    System.out.println("Fecha: "+movimiento.getFecha());
    System.out.println("-----------------------------");
}
}}