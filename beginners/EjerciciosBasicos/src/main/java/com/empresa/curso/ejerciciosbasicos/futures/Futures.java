package com.empresa.curso.ejerciciosbasicos.futures;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Callable;

public class Futures implements Callable<String> {

    private String ruta;

    public Futures(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public String call() throws Exception {
        
        long timestamp = System.currentTimeMillis();
        String fileName = "file_" + timestamp + ".txt";

        Path path = Path.of(ruta, fileName);

        Files.writeString(path, "Fichero creado por: " + Thread.currentThread().getName());

        return "Creado: " + fileName;
    }
}
