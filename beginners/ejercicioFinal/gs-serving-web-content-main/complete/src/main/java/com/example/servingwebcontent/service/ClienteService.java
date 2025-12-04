package com.example.servingwebcontent.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.servingwebcontent.entity.ClienteEntity;
import com.example.servingwebcontent.repository.ClienteRepository;

import java.util.List;
//import java.io.FileWriter;
//import java.io.IOException;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public void guardarCliente(ClienteEntity cliente) {
        clienteRepository.save(cliente);
    }

    public List<ClienteEntity> obtenerTodos() {
    return (List<ClienteEntity>) clienteRepository.findAll();
}
}
