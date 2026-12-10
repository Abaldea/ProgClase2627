// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s06_repaso_objetos;

/**
 * Repaso de objetos: atributos, constructores, this(...),
 * modificadores, getters/setters y toString(). Sin static.
 * DAM 09/12/2026
 */

public class Principal {
    static void main() {
        double pi = Math.PI;

        int max = Integer.MAX_VALUE;

        Arma a1 = new Arma("Hacha macabra", 80, 10);
        System.out.println(a1);

        Personaje piesGuarros = new Personaje("PiesGuarros", 20, 5, 3,a1);
        System.out.println(piesGuarros);

        Personaje enemigo1 = new Personaje("Goblin", 20, 3, 1, null );

        do {
            System.out.println("enemigo ANTES DE PEGARLE DURAMENTE: " + enemigo1);
            piesGuarros.pegar(enemigo1);

            System.out.println("enemigo DESPUÉS: " + enemigo1);

            if(enemigo1.isVivo()) {
                System.out.println("heroe ANTES DE PEGARLE DURAMENTE: " + piesGuarros);

                //CONTRAATAQUE
                enemigo1.pegar(piesGuarros);

                System.out.println("heroe DESPUÉS: " + piesGuarros);

            }
        }while(piesGuarros.isVivo() && enemigo1.isVivo());

        if(piesGuarros.isVivo()){
            System.out.println("Gana: " + piesGuarros.getNombre());
        }
        else {
            System.out.println("Gana: " + enemigo1.getNombre());

        }

    }
}
