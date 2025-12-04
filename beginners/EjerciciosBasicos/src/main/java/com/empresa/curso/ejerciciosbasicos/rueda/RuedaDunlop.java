package com.empresa.curso.ejerciciosbasicos.rueda;

public class RuedaDunlop implements Rueda {

    private boolean pinchada = false;

    @Override
    public void rodar(int velocidad) {
        System.out.println("Rueda Dunlop rodando a " + velocidad + " km/h");

        // Simulación de pinchazo (15% probabilidad)
        if (Math.random() < 0.15) {
            pinchada = true;
            System.out.println("Rueda Dunlop se ha pinchado");
        }
    }

    @Override
    public void inflar() {
        System.out.println("Inflando rueda Dunlop");
    }

    @Override
    public void instalar() {
        System.out.println("Instalando rueda Dunlop");
    }

    @Override
    public boolean estaPinchada() {
        return pinchada;
    }
}

