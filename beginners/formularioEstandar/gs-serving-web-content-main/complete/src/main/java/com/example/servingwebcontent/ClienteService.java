package com.example.servingwebcontent;

import org.springframework.stereotype.Service;
import java.io.FileWriter;
import java.io.IOException;

@Service
public class ClienteService {

    public void crearTxt(Cliente cliente) {
        try (FileWriter writer = new FileWriter("C:/Users/jjcastrol/Desktop/ejercicio15/cliente.txt", true)) {
            writer.write("Nombre:" + cliente.getNombre() + "\n");
            writer.write("Email:" + cliente.getEmail() + "\n");
            writer.write("-------------------------------\n"); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
