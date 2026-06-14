package model;

import java.util.ArrayList;
import java.util.List;

public class Funcion {
    private Pelicula Pelicula;
    private String horario;
    private int capacidadSala;

    private int asientosDisponibles;
    private List<Entrada> entradasVendidas;

    public Funcion(Pelicula pelicula, String horario, int capacidadSala, int asientosDisponibles, List<Entrada> entradasVendidas) {
        Pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = capacidadSala;
        this.asientosDisponibles = asientosDisponibles;
        this.entradasVendidas = new ArrayList<>();
    }

    public Pelicula getPelicula() {
        return Pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    @Override
    public String toString() {
        return getPelicula().getTitulo() + " - " + horario + " Horas - Capacidad: " + capacidadSala + " Asientos";
    }
}
