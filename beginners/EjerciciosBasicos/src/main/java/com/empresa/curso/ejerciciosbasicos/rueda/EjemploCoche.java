package com.empresa.curso.ejerciciosbasicos.rueda;

import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class EjemploCoche {

    public static void main(String[] args) throws IOException, InterruptedException, ExecutionException {
        FabricaRuedas fabrica = new FabricaRuedas();
        Coche coche = new Coche(fabrica);

        //Ejercicio 5
        //Object[] oa = new Object[100];
        Collection<Object> co = new ArrayList<Object>();
        Number[] na = new Number[100];
        //Collection<String> cs = new ArrayList<String>();
        // T inferred to be Object
        fromArrayToCollection(na, co);

        // compile-time error
        //fromArrayToCollection(na, cs);
        //Ejercicio 5 fin

        //Ejercicio 6
        Path path = Paths.get("data/test.xml");

        AsynchronousFileChannel fileChannel =
        AsynchronousFileChannel.open(path, StandardOpenOption.READ);

        ByteBuffer buffer = ByteBuffer.allocate(1024);
        long position = 0;

        Future<Integer> operation = fileChannel.read(buffer, position);
        // esperar a que termine la lectura asíncrona
        operation.get();

        buffer.flip();
        byte[] data = new byte[buffer.limit()];
        buffer.get(data);
        System.out.println(new String(data));
        buffer.clear();
        //Ejercicio 6 fin

        coche.rodar(100);
    }

    static <PACO> void fromArrayToCollection(PACO[] a, Collection<PACO> c) {
        if (a == null || c == null) return;
        for (PACO o : a) {
            c.add(o); // añade la referencia; no clona objetos
        }
    }
}
