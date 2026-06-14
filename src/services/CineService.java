package services;

import model.Cliente;
import model.Entrada;
import model.Funcion;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Funcion> funciones = new ArrayList<>();
    private List<Entrada> entradas = new ArrayList<>();

    Funcion funcion;

    private Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int opcion;

        do {
            System.out.println("Cine de la esquina!");
            System.out.println("""
                    1) Crear cliente
                    2) Ver cartelera
                    3) Crear función
                    4) Comprar entrada
                    5) Ver entradas del cliente
                    0) Salir
                    """);

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> crearCliente();
                case 2 -> verCartelera();
                case 3 -> crearFuncion();
                case 4 -> comprarEntrada();
                case 5 -> verEntradasCliente();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }


    // 1) CLIENTES
    private void crearCliente() {
        System.out.print("Nombre cliente: ");
        String nombre = sc.nextLine();

        clientes.add(new Cliente(nombre));
    }

    // 2) CARTELERA
    private void verCartelera() {
        if (funciones.isEmpty()) {
            System.out.println("No hay funciones disponibles");
            return;
        }

        for (int i = 0; i < funciones.size(); i++) {
            System.out.println(i + ") " + funciones.get(i).toString()); //sigue saliendo como model.funcion@2312 con el toString
        }
    }

    // 3) FUNCIONES
    private void crearFuncion() {

        if (clientes.isEmpty()) {
            System.out.println("Primero crea clientes o películas");
            return;
        }

        System.out.print("Título película: ");
        String titulo = sc.nextLine();

        System.out.print("Duración: ");
        int duracion = sc.nextInt();
        sc.nextLine();

        Pelicula pelicula = new Pelicula(titulo, duracion);

        System.out.print("Horario: ");
        String horario = sc.nextLine();

        System.out.print("Capacidad sala: ");
        int capacidad = sc.nextInt();
        sc.nextLine();

        Funcion funcion = new Funcion(pelicula, horario, capacidad, capacidad, new ArrayList<>());

        funciones.add(funcion);
    }

    // 4) COMPRAR ENTRADA
    private void comprarEntrada() {
        try {

            if (clientes.isEmpty() || funciones.isEmpty()) {
                System.out.println("Faltan clientes o funciones");
                return;
            }

            System.out.println("Clientes:");
            for (int i = 0; i < clientes.size(); i++) {
                System.out.println(i + ") " + clientes.get(i).getNombre());
            }

            System.out.print("Elige cliente: ");
            int c = sc.nextInt();

            System.out.println("Funciones:");
            for (int i = 0; i < funciones.size(); i++) {
                System.out.println(i + ") " + funciones.get(i));
            }

            System.out.print("Elige función: ");
            int f = sc.nextInt();

            System.out.print("Asiento: ");
            int asiento = sc.nextInt();
            sc.nextLine();

            // validar índices
            if (c < 0 || c >= clientes.size() || f < 0 || f >= funciones.size()) {
                System.out.println("Selección inválida.");
                return;
            }

            Funcion funcion = funciones.get(f);

            // validar capacidad
            if (asiento < 0 || asiento > funcion.getCapacidadSala()) {
                System.out.println("Asiento fuera de rango.");
                return;
            }

            // validar duplicados
            for (Entrada e : entradas) {
                if (e.getFuncion().equals(funcion) && e.getAsiento() == asiento) {
                    System.out.println("Ese asiento ya está ocupado.");
                    return;
                }
            }
            /*if (asiento >= 0 && asiento <= funcion.getCapacidadSala())*/
            // crear entrada
            Entrada entrada = new Entrada(clientes.get(c), funcion, asiento);
            /*Entrada entrada = new Entrada(clientes.get(c), funciones.get(f), asiento);*/
            entradas.add(entrada);

            System.out.println("Entrada comprada correctamente");
        } catch (
                Exception e) {
            System.out.println("cometiste un error y nunca se te perdonara por ello... intenta de nuevo.");
            sc.nextLine();
        }
    }

    // 5) VER ENTRADAS
    private void verEntradasCliente() {

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes.");
            return;
        }

        System.out.println("Clientes:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + ") " + clientes.get(i).getNombre());
        }

        System.out.print("Elige cliente: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 0 || index >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        Cliente cliente = clientes.get(index);

        for (Entrada e : entradas) {
            if (e.getCliente().equals(cliente)) {
                e.mostrarEntrada();
                System.out.println("-------------");
            }
        }

    }
}
