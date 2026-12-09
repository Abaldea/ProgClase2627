// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s6_repaso_objetos;

public class Personaje {
    private String nombre;
    private int vida;
    private int fuerza;
    private int agilidad;
    private Arma armaPersonaje;
    private boolean vivo = true;

    public Personaje(String nombre, int vida, int fuerza, int agilidad, Arma armaPersonaje) {
        this.setNombre(nombre);
        this.setVida(vida);
        this.setFuerza(fuerza);
        this.setAgilidad(agilidad);
        this.setArma(armaPersonaje);
    }

    public Personaje(String nombre, int vida, int fuerza, int agilidad) {
        this.nombre = nombre;
        this.vida = vida;
        this.fuerza = fuerza;
        this.agilidad = agilidad;
    }

    public Arma getArma() {
        return armaPersonaje;
    }

    public void setArma(Arma armaPersonaje) {
        this.armaPersonaje = armaPersonaje;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida <= 0) {
            this.vida = 0;
            this.setVivo(false);
        } else {
            this.vida = vida;
        }
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        this.agilidad = agilidad;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public void pegar(Personaje enemigo) {
        int numero = (int) (Math.random() * 10) + 1; //random de 1 a 10
        int damageActual = 0;
        int duraActual = 0;

        if (numero <= this.getAgilidad()) {//pego

            if (this.armaPersonaje != null && !this.armaPersonaje.isRota()) {
                duraActual = this.armaPersonaje.getDura();
                damageActual = (this.getFuerza() + this.armaPersonaje.getDamage());

                //quitar durabilidad
                duraActual--;
                this.armaPersonaje.setDura(duraActual);
            }
            else {
                damageActual = this.getFuerza();
            }

            System.out.println("\tEstá pegando: " + this.getNombre() + "\timpacto de daño: " + damageActual);
            int vidaAntesEnemigo = enemigo.getVida();
            int vidaDespuesEnemigo = vidaAntesEnemigo - damageActual;
            enemigo.setVida(vidaDespuesEnemigo);

        } else {
            System.out.println("\tEstá intentando pegar: " + this.getNombre() + "casi casi");
        }
    }


    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", fuerza=" + fuerza +
                ", agilidad=" + agilidad +
                ", armaPersonaje=" + armaPersonaje +
                '}';
    }
}
