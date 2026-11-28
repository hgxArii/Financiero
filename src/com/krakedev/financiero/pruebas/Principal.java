package com.krakedev.financiero.pruebas;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class Principal {

    public static void main(String[] args) {

        Banco banco = new Banco();

        Cliente cliente1 = new Cliente(
            "1723456789", "Juan", "Perez"
        );

        Cliente cliente2 = new Cliente(
            "1712345678", "Maria", "Lopez"
        );

        Cuenta cuenta1 = banco.crearCuenta(cliente1);
        Cuenta cuenta2 = banco.crearCuenta(cliente2);

        banco.depositar(1000, cuenta1);

        System.out.println("DEPOSITO REALIZADO");

        banco.transferir(300, cuenta1, cuenta2);

        System.out.println("\nCUENTA 1");
        cuenta1.imprimir();

        System.out.println("\nCUENTA 2");
        cuenta2.imprimir();
    }
}
