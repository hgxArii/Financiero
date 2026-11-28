package com.krakedev.financiero.pruebas;

import com.krakedev.financiero.entidades.Cuenta;

public class TestCuenta {

    public static void main(String[] args) {

        Cuenta cuenta = new Cuenta("1000");

        cuenta.setPropietario(null);

        try {
            cuenta.imprimir();

        } catch (NullPointerException e) {
            System.out.println("Error: NullPointerException");
            System.out.println("El objeto propietario esta en null");
        }

        System.out.println("\nSOLUCION DEL ERROR");

        Cuenta cuenta2 = new Cuenta("1001");

        cuenta2.imprimir();
    }
}