package com.aula.classes;

public class Circulo extends Forma{
    private double raio;

    public Circulo(double raio) {
        super(0, 3.1415*raio*raio);
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public void imprimeArea(){
        System.out.println("Area do Circulo: "+super.area);
    }
}
