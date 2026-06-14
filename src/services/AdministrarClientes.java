package services;

import model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class AdministrarClientes {

    List<Cliente> clientes = new ArrayList<>();
    public void crearCliente(String nombre){
        var cliente = new Cliente(nombre);
                clientes.add(cliente);
    } //este fue para ingresar un cliente

    public void mostrarClientes(){
        for (Cliente cliente : clientes){
            System.out.println(cliente.getNombre());
        }
    }//para la opcion 3 mostrar clientes

    public List<Cliente> getclientes(){
        return clientes;
    }
}
