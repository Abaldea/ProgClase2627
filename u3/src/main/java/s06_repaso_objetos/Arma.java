// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s06_repaso_objetos;

public class Arma {
    private String nombre;
    private int dura = 100;
    private int damage;
    private boolean rota;

    public Arma(String nombre, int dura, int damage) {
        this.setNombre(nombre);
        this.setDura(dura);
        this.setDamage(damage);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDura() {
        return dura;
    }

    public void setDura(int dura) {
        if (dura <= 0) {
            this.dura = 0;
            this.setRota(true);
        } else {
            this.dura = dura;
        }
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public boolean isRota() {
        return rota;
    }

    public void setRota(boolean rota) {
        this.rota = rota;
    }

    @Override
    public String toString() {
        return "Arma{" +
                "nombre='" + nombre + '\'' +
                ", dura=" + dura +
                ", damage=" + damage +
                ", rota=" + rota +
                '}';
    }
}
