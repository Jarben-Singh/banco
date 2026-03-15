package com.banco.servicio;

import com.banco.exception.CaracterFaltante;
import com.banco.model.Cliente;
import com.banco.repository.ClienteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;


    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> getClientes() {
        return clienteRepository.getClientes();
    }

    public Cliente guardarCliente(Cliente cliente){

        boolean validEmail = cliente.getEmail().contains("@");

        if(!validEmail){
            log.warn("Email no válido " + cliente.getEmail());
            throw new CaracterFaltante("El email debe contener @");
        }
        return clienteRepository.guardarCliente(cliente);
    }
}
