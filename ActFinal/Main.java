import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> productos = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n        MENÚ\n");
            System.out.println("_____________________");
            System.out.println("1. Registrar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir\n");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();

                    productos.add(new Product(id, nombre, precio, stock));
                    System.out.println("Producto registrado");
                    break;

                case 2:
                    for (Product p : productos) {
                        System.out.println(
                                p.getId() + " - " +
                                        p.getNombre() + " - $" +
                                        p.getPrecio() + " - Stock: " +
                                        p.getStock());
                    }
                    break;

                case 3:
                    System.out.print("ID a buscar: ");
                    int buscarId = sc.nextInt();

                    for (Product p : productos) {
                        if (p.getId() == buscarId) {
                            System.out.println("Encontrado: " + p.getNombre());
                        }
                    }
                    break;

                case 4:
                    System.out.print("ID a actualizar: ");
                    int actualizarId = sc.nextInt();

                    for (Product p : productos) {
                        if (p.getId() == actualizarId) {
                            sc.nextLine();
                            System.out.print("Nuevo nombre: ");
                            p.setNombre(sc.nextLine());

                            System.out.print("Nuevo precio: ");
                            p.setPrecio(sc.nextDouble());

                            System.out.print("Nuevo stock: ");
                            p.setStock(sc.nextInt());

                            System.out.println("Producto actualizado");
                        }
                    }
                    break;

                case 5:
                    System.out.print("ID a eliminar: ");
                    int eliminarId = sc.nextInt();

                    for (int i = 0; i < productos.size(); i++) {
                        if (productos.get(i).getId() == eliminarId) {
                            productos.remove(i);
                            System.out.println("Producto eliminado");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;
            }
        } while (opcion != 6);
        sc.close();
    }
}
