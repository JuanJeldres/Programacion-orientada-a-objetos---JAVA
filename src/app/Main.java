package app;

import model.Cliente;
import model.Entrada;
import model.Funcion;
import services.AdministrarClientes;
import services.AdministrarPeliculas;
import services.CineService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //flujo en linea
        CineService servicioOnline = new CineService();
        servicioOnline.iniciar();





















        //menu a medio morir saltando

        //menu
        /*Scanner sc = new Scanner(System.in);
        var adminClientes = new AdministrarClientes();
        var adminPelis = new AdministrarPeliculas();

        Funcion funcion = null;
        Entrada entrada = null;*/
        /*Funcion funcion = new Funcion("King Kong", "20:00", 80, 10, null);*/
        //interaccion usuario

        //opciones del menu
        /*int opcion;
        do {
            System.out.println("""
                    ### Sistema de cine ###
                    1. Registrar cliente
                    2. Registrar pelicula
                    3. Mostrar clientes
                    4. Mostrar peliculas
                    5. Crear funcion
                    6. Crear entrada
                    7. Mostrar Entrada
                    8. Salir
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
                    System.out.println("duracion en minutos: ");
                    int duracion = sc.nextInt();
                    adminPelis.crearpelicula(peli, duracion);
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
                    System.out.println("Crear funcion como Admin");*/
                    /*System.out.println("pelicula: ");
                    String peliadmin = sc.nextLine()
                    System.out.println("horario de funcion: ");
                    String horafuncion = sc.nextLine();
                    System.out.println("capacidad de la sala");
                    int capacidadadmin = sc.nextInt();
                    System.out.println(peliadmin + horafuncion + capacidadadmin);
                    break;*/
                    /*if (adminPelis.getPeliculas().isEmpty()) {
                        System.out.println("Primero debes registrar una película.");
                        break;
                    }

                    System.out.println("Horario:");
                    String horario = sc.nextLine();

                    System.out.println("Capacidad de la sala:");
                    int capacidad = sc.nextInt();
                    sc.nextLine();

                    funcion = new Funcion(
                            adminPelis.getPeliculas().get(0), horario, capacidad, capacidad, null);
                    System.out.println("funcion creada");
                    break;
                case 6:
                    System.out.println("Crear Entrada");*/
                    /*System.out.println("escoja su asiento: ");
                    int asientoCliente = sc.nextInt();
                    break;*/
                /*if (adminClientes.getclientes().isEmpty()) {
                    System.out.println("Primero debes registrar un cliente.");
                    break;
                }
                if (funcion == null) {
                    System.out.println("Primero debes crear una función.");
                    break;
                }
                System.out.println("Número de asiento: ");
                int asiento = sc.nextInt();
                sc.nextLine();
                entrada = new Entrada(
                        adminClientes.getclientes().get(0),
                        funcion,
                        asiento
                );
                System.out.println("Entrada creada");
                break;
                case 7:
                    if (entrada == null) {
                        System.out.println("No hay entrada creada.");
                        break;
                    }

                    entrada.mostrarEntrada();
                    break;
                case 8:
                    System.out.println("saliendo del sistema");
                    break;
                default:
                    System.out.println("opcion no valida");
            }

        } while (opcion != 8);
        sc.close();*/
    }
}
