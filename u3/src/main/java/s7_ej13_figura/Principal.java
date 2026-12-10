// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s7_ej13_figura;

public class Principal {
    static void main() {
        Figura f1 = new Figura(4,"rojo");
        Figura f2 = new Figura(4,"rojo");
        Figura f3 = new Figura();
        Figura f4 = new Figura(8);

        // ESTO ESTÁ MAL
        if(f1 == f2){
            System.out.println("COMPROBAR 1: las figuras son iguales");
        }
        else{
            System.out.println("COMPROBAR 1: las figuras NO son iguales");
        }

        int numLadosf1 = f1.getNumLados();
        int numLadosf2 = f2.getNumLados();

        String colorf1 = f1.getColor();
        String colorf2 = f2.getColor();

        if (f1.getNumLados()==f2.getNumLados() && f1.getColor().equals(f2.getColor())){
            System.out.println("COMPROBAR 2: las figuras son iguales");
        }
        else {
            System.out.println("COMPROBAR 2: las figuras NO son iguales");
        }

        System.out.println(f3);
        System.out.println("\t voy a imprimir info de la clase");
        System.out.println(Figura.getNumFiguras());



    }
}