import Inventario.GestorInventario;

public class App {
    public static void main(String[] args) throws Exception {
       GestorInventario gestor = new GestorInventario(new Inventario.Admin("Danna Salas"));
       gestor.start();
    }
}
