package app;

import services.AdministrarClientes;
import services.AdministrarPeliculas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //menu
        Scanner sc = new Scanner(System.in);
        var adminClientes = new AdministrarClientes();
        var adminPelis = new AdministrarPeliculas();
        //interaccion usuario

        //opciones del menu
        int opcion;
        do {
            System.out.println("""
                    ### Sistema de cine ###
                    1. Registrar cliente
                    2. Registrar pelicula
                    3. Mostrar clientes
                    4. Mostrar peliculas
                    5. Salir
                    """);
            System.out.print("Selecciona una upcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); //limpia enter
            //listo el menu
            //ahora crearemos switch para jugar con cada opcion
            switch (opcion) {
                case 1:
                    System.out.println("Registrar cliente: ");
                    String nombre = sc.nextLine();
                    adminClientes.crearCliente(nombre); //cuando el cliente aprete 1 el usuario podra incorporar el nombre y seguir la logica del atributo crearCliente usando el parametro nombre
                    break;
                case 2:
                    System.out.println("Registrar pelicula");
                    String peli = sc.nextLine();
                    adminPelis.crearpelicula(peli);
                    break;
                case 3:
                    System.out.println("mostrar clientes:");
                    adminClientes.mostrarClientes(); //sigue la logica del administrar cliente en el atributo mostrarClientes
                    break;
                case 4:
                    System.out.println("Mostrar pelicula");
                    adminPelis.mostrarPelis();
                    break;
                case 5:
                    System.out.println("saliendo del sistema");
                    break;
                default:
                    System.out.println("opcion no valida");
            }

        } while (opcion != 5);
        sc.close();
    }
}
