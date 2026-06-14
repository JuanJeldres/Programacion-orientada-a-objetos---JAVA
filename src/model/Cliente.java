package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona{
    //herada String nombre

    public Cliente(String nombre) {
        super(nombre);
    }


    /*public String getNombre() {
        return nombre;
    }*/
    private List<Entrada> entradas = new ArrayList<>();

    public List<Entrada> getEntradas(){
        return entradas;
    }
}
