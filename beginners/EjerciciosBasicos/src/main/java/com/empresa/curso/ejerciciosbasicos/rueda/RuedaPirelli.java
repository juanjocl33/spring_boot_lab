package com.empresa.curso.ejerciciosbasicos.rueda;

public class RuedaPirelli implements Rueda {

    private boolean pinchada = false;

    @Override
    public void rodar(int velocidad) {
        System.out.println("Rueda Pirelli rodando a " + velocidad + " km/h");

        // Simulación de pinchazo (10% probabilidad)
        if (Math.random() < 0.1) {
            pinchada = true;
            System.out.println("Rueda Pirelli se ha pinchado");
        }
    }

    @Override
    public void inflar() {
        System.out.println("Inflando rueda Pirelli");
    }

    @Override
    public void instalar() {
        System.out.println("Instalando rueda Pirelli");
    }

    @Override
    public boolean estaPinchada() {
        return pinchada;
    }
}
