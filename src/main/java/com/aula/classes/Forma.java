package com.aula.classes;

public class Forma {
    protected int qtdLados;
    protected double area;

    public Forma(){}

    public Forma(int qtdLados, double area) {
        this.qtdLados = qtdLados;
        this.area = area;
    }

    public int getQtdLados() {
        return qtdLados;
    }

    public void setQtdLados(int qtdLados) {
        this.qtdLados = qtdLados;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }
}
