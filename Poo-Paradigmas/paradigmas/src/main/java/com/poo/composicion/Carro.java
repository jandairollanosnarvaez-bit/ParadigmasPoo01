package com.poo.composicion;

public class Carro {

    private Motor motor;

    public Carro() {
        motor = new Motor(); // composición
    }

    public void arrancar() {
        motor.encender();
        System.out.println("Carro en marcha");
    }
}