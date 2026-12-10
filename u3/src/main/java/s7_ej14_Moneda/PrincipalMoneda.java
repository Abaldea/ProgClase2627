// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Manuel J. Abaldea
package s7_ej14_Moneda;

public class PrincipalMoneda {
    static void main() {
        new Moneda();
        new Moneda(2);
        new Moneda();
        System.out.println(Moneda.getCreadas());
    }

}
