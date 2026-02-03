package com.example.app.registro.service;

import com.example.app.registro.entity.Cliente;

import java.util.List;

public interface IClienteService {

    //Alta
    public void crearCliente(Cliente cliente);

    //Lectura de un Objeto
    public Cliente traerCliente(Integer idCliente);

    //Lectura de la lista de Objetos
    public List<Cliente> traerListaClientes();

    //Borrar
    public void borrarCliente(Integer idCliente);


}
