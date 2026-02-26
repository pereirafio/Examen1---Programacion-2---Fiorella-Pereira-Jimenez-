/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;
/**
 *
 * @author laboratorio
 */
import entidades.Usuario;
import logica.ServicioUsuario;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ServicioUsuario servicio =
                new ServicioUsuario("usuarios.txt");

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE USUARIOS ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (opcion) {

                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = scanner.nextLine();

                        System.out.print("Correo: ");
                        String correo = scanner.nextLine();

                        servicio.registrarUsuario(nombre, correo);
                        System.out.println("Usuario registrado correctamente.");
                        break;

                    case 2:
                        List<Usuario> usuarios =
                                servicio.obtenerUsuarios();

                        if (usuarios.isEmpty()) {
                            System.out.println("No existen usuarios registrados.");
                        } else {
                            System.out.println("\nLista de usuarios:");
                            for (Usuario u : usuarios) {
                                System.out.println(
                                        "Nombre: " + u.getNombre()
                                                + " | Correo: "
                                                + u.getCorreo());
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Finalizando el sistema.");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: "
                        + e.getMessage());

            } catch (IOException e) {
                System.out.println("Error al acceder al archivo.");
            }

        } while (opcion != 3);

        scanner.close();
    }
}