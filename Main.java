import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TelefonoMovil telefono = new TelefonoMovil("673204763");

        boolean salir = false;

        while (!salir) {
            System.out.println("Opciones:");
            System.out.println("0 - Salir");
            System.out.println("1 - Imprimir contactos");
            System.out.println("2 - Agregar nuevo contacto");
            System.out.println("3 - Buscar contacto por nombre");
            System.out.println("4 - Eliminar contacto");
            System.out.print("Elige una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 0:
                    salir = true;
                    System.out.println("Saliendo...");
                    break;

                case 1:
                    System.out.println("\nLista de contactos:");
                    telefono.printContacts();
                    break;

                case 2:
                    System.out.print("Nombre del nuevo contacto: ");
                    String nombreNuevo = scanner.nextLine();
                    System.out.print("Número del nuevo contacto: ");
                    String numeroNuevo = scanner.nextLine();

                    Contacto nuevo = new Contacto(nombreNuevo, numeroNuevo);
                    if (telefono.addNewContact(nuevo)) {
                        System.out.println("Contacto agregado con éxito.");
                    } else {
                        System.out.println("Error: el contacto ya existe.");
                    }
                    break;

                case 3:
                    System.out.print("Nombre del contacto a buscar: ");
                    String nombreBuscar = scanner.nextLine();
                    Contacto encontrado = telefono.queryContact(nombreBuscar);
                    if (encontrado != null) {
                        System.out.println("Contacto encontrado: " +
                                encontrado.getName() + " -> " + encontrado.getPhoneNumber());
                    } else {
                        System.out.println("El contacto no existe.");
                    }
                    break;

                case 4:
                    System.out.print("Nombre del contacto que se desea eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    Contacto contactoEliminar = telefono.queryContact(nombreEliminar);
                    if (contactoEliminar != null && telefono.removeContact(contactoEliminar)) {
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("Lo siento. El contacto no existe.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
    }
}
