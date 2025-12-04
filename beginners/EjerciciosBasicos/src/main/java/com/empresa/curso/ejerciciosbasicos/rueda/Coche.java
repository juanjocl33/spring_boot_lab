package com.empresa.curso.ejerciciosbasicos.rueda;

/**
 * Clase Coche que contiene un array de ruedas y una rueda de repuesto.
 * Si al rodar una rueda pincha, se sustituye por la rueda de repuesto.
 */
public class Coche {
    private Rueda[] ruedas;      // 4 ruedas normales
    private Rueda ruedaRepuesto; // 1 rueda extra

    public Coche(FabricaRuedas fabrica) {

        ruedas = new Rueda[4];

        // Crear 4 ruedas
        for (int i = 0; i < 4; i++) {
            ruedas[i] = fabrica.crearRueda();
            ruedas[i].instalar();
        }

        // Crear repuesto
        ruedaRepuesto = fabrica.crearRueda();
        System.out.println("Rueda de repuesto instalada en el maletero\n");
    }

    public void rodar(int velocidad) {
        System.out.println(" El coche empieza a rodar...\n");

        for (int i = 0; i < ruedas.length; i++) {

            ruedas[i].rodar(velocidad);

            if (ruedas[i].estaPinchada()) {
                if (ruedaRepuesto != null) {
                    System.out.println(" La rueda " + i + " se pinchó. Cambiando por la de repuesto...");
                    ruedas[i] = ruedaRepuesto;
                    ruedaRepuesto = null;
                } else {
                    System.out.println(" La rueda " + i + " se pinchó y NO queda repuesto.");
                }
            }
        }
    }
}







