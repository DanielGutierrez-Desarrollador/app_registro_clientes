package com.example.app.registro.service;

import com.example.app.registro.entity.Cliente;
import com.example.app.registro.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService{

    private final ClienteRepository clienteRepo;

    @Autowired
    public ClienteService(ClienteRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    @Override
    public void crearCliente(Cliente cliente) {
        clienteRepo.save(cliente);
    }

    @Override
    public Cliente traerCliente(Integer idCliente) {
        Cliente clienteBd = clienteRepo.findById(idCliente).orElse(null);
        return clienteBd;
    }

    @Override
    public List<Cliente> traerListaClientes() {
        List<Cliente> listaDeClientes = clienteRepo.findAll();

        return listaDeClientes;
    }

    @Override
    public void borrarCliente(Integer idCliente) {
        clienteRepo.deleteById(idCliente);
    }

}
