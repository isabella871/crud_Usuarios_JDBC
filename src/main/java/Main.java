import java.util.Scanner;

import model.Usuarios;
import repository.UsuariosRepository;

public class Main {
    /**
     * @param args
     */
    public static void main(final String[] args) {
        final Scanner scanner = new Scanner(System.in);
        int opcion;

        final UsuariosRepository usuariosRepository = new UsuariosRepository();

        do{
            System.out.println("Menú Usuarios: \n 1. Añadir un usuario \n 2. Consultar usuarios \n 3. Editar un usuario \n 4. Eliminar un usuario \n 5. Salir");
            System.err.print("Seleccione una opción: ");
            opcion = scanner.nextInt();


            switch (opcion) {
                case 1:
                        System.out.println("");
                        /* Pedir nombre */
                        System.out.print("Ingrese su nombre:");
                        final String nombre = scanner.next();
                        scanner.nextLine();

                        /* Pedir edad */
                        System.out.print("Ingresa tu edad: ");
                        final Long edad = scanner.nextLong();

                        final Usuarios usuario = new Usuarios(nombre, edad);
                        usuariosRepository.insertarUsuario(usuario);
                        System.out.println("");
                    break;


                case 2:
                        System.out.println("");
                        usuariosRepository.listarUsuarios();
                        System.out.println("");
                    break;


                case 3:
                        System.out.println("");

                        System.out.print("Ingrese el id: ");
                        Long id = scanner.nextLong();

                        System.out.print("Modifique nombre: ");
                        String nombreNuevo = scanner.next();
                        scanner.nextLine();

                        System.out.print("Modifique su edad: ");
                        Long nuevaEdad = scanner.nextLong();

                        final Usuarios updateUsuario = new Usuarios(nombreNuevo, nuevaEdad);

                        updateUsuario.setId(id);
                        usuariosRepository.editarUsuarios(updateUsuario);;
                        System.out.println("");
                    break;


                case 4:
                        System.out.println("");
                        System.out.print("Ingrese el id del usuario: ");
                        final Long idDelete = scanner.nextLong();

                        final Usuarios deleteUsuario = new Usuarios(idDelete);
                        deleteUsuario.setId(idDelete);
                        usuariosRepository.eliminarUsuarios(deleteUsuario);
                        System.out.println("");
                    break;
            
                default:
                        System.out.println("Saliendo del menú");
                    break;
            }
        }while (opcion != 5);
        scanner.close();
    }
}
