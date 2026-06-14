package model;

public class Entrada {
    private Cliente cliente;
    private Funcion funcion;
    private int Asiento;

    public Entrada(Cliente cliente, Funcion funcion, int asiento) {
        this.cliente = cliente;
        this.funcion = funcion;
        Asiento = asiento;
    }

    public void mostrarEntrada(){
        System.out.println("Cliente: " + getCliente().getNombre());
        System.out.println("Película: " + getFuncion().getPelicula());
        System.out.println("Horario: " + getFuncion().getHorario());
        System.out.println("Asiento: " + getAsiento());
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getAsiento() {
        return Asiento;
    }
}
