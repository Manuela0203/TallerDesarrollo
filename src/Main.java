import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca("Biblioteca");
        Prestamos prestamos = new Prestamos();

        int opcion;

        do {

            System.out.println("\n===== MENU BIBLIOTECA =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Listar libros disponibles");
            System.out.println("3. Registrar cliente");
            System.out.println("4. Generar prestamo");
            System.out.println("5. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("ID libro: ");
                    int idLibro = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    System.out.print("Fecha publicacion: ");
                    String fecha = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    biblioteca.getInventario().agregarLibro(
                            idLibro,
                            titulo,
                            autor,
                            editorial,
                            fecha,
                            categoria
                    );

                    System.out.println("Libro agregado correctamente.");

                    break;

                case 2:

                    biblioteca.getInventario().listarDisponibles();

                    break;

                case 3:

                    System.out.print("ID cliente: ");
                    String id = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Numero telefono: ");
                    String numero = sc.nextLine();

                    System.out.print("Residencia: ");
                    String residencia = sc.nextLine();

                    Cliente nuevo = new Cliente(id, nombre, numero, residencia, false);

                    biblioteca.registrarCliente(nuevo);

                    System.out.println("Cliente registrado correctamente.");

                    break;

                case 4:

                    System.out.print("ID del libro: ");
                    int idLibroPrestamo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("ID del cliente: ");
                    String idCliente = sc.nextLine();

                    prestamos.configurarPrestamo(
                            biblioteca.getClientes().toArray(new Cliente[0]),
                            biblioteca.getInventario()
                    );

                    prestamos.generarPrestamo(idLibroPrestamo, idCliente);

                    break;

                case 5:

                    System.out.print("ID del libro: ");
                    int libroDev = sc.nextInt();
                    sc.nextLine();

                    System.out.print("ID del cliente: ");
                    String clienteDev = sc.nextLine();

                    prestamos.devolverLibro(libroDev, clienteDev);

                    break;

                case 0:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}