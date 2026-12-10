// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s7_ej13_figura;

public class Figura {
    private int numLados;
    private String color;
    private static int numFiguras;

    public Figura(){
        this(0);
        //System.out.println("Constructor 1");
        //numFiguras ++;  ESTO ESTÁ MAL
    }

    public Figura(int numLados) {
        this(numLados, "blanco");
        // System.out.println("Constructor 2");
        //numFiguras ++;ESTO ESTÁ MAL

    }

    public Figura(int numLados, String color) {
        //this.numLados = numLados;
        this.setNumLados(numLados);
        this.setColor(color);
        // System.out.println("Constructor 3");
        numFiguras ++;

    }

    public int getNumLados() {
        return numLados;
    }

    public void setNumLados(int numLados) {
        this.numLados = numLados;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public static int getNumFiguras(){
        return numFiguras;
    }

    @Override
    public String toString() {
        return "Figura{" +
                "numLados=" + numLados +
                ", color='" + color + '\'' +
                ", Número de objetos figura: " + numFiguras +
                '}';
    }


}