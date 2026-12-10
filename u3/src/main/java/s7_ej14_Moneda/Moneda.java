// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s7_ej14_Moneda;

public class Moneda {
    private static int creadas = 0;
    private int valor;

    public Moneda() {
        this(1);
        creadas++;
    }

    public Moneda(int valor) {
        this.valor = valor;
        creadas++;
    }

    public static int getCreadas() {
        return creadas;
    }
}