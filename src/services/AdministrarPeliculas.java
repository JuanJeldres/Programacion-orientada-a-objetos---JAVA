package services;

import model.Pelicula;

import java.util.ArrayList;
import java.util.List;

public class AdministrarPeliculas {
    List<Pelicula> peliculas = new ArrayList<>();
    public void crearpelicula(String titulo, int duracion){
        var nuevapeli = new Pelicula(titulo, duracion); //pendiente seguir con formato de administrarclientes
        peliculas.add(nuevapeli);
    }

    public void mostrarPelis(){
        for (Pelicula peli : peliculas){
            System.out.println(peli.getTitulo() + ", duración de " + peli.getDuracion() + " minutos.");
        }
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }
}
