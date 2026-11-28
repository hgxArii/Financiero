package com.krakedev.financiero.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.servicios.Banco;

public class BancoTest {

    private Banco banco;
    private Cliente cliente;
    private Cuenta cuenta1;
    private Cuenta cuenta2;

    @BeforeEach
    public void preparar() {

        banco = new Banco();

        cliente = new Cliente(
            "1723456789",
            "Juan",
            "Perez"
        );

        cuenta1 = banco.crearCuenta(cliente);
        cuenta2 = banco.crearCuenta(cliente);
    }

    @Test
    public void testCrearCuenta() {

        assertEquals("1000", cuenta1.getId());
        assertEquals("1001", cuenta2.getId());

        assertEquals(cliente, cuenta1.getPropietario());
        assertEquals("A", cuenta1.getTipo());
    }

    @Test
    public void testDepositar() {

        boolean resultado = banco.depositar(500, cuenta1);

        assertTrue(resultado);
        assertEquals(500, cuenta1.getSaldoActual());
    }

    @Test
    public void testDepositarMontoInvalido() {

        boolean resultado = banco.depositar(-100, cuenta1);

        assertFalse(resultado);
        assertEquals(0, cuenta1.getSaldoActual());
    }

    @Test
    public void testRetirar() {

        banco.depositar(500, cuenta1);

        boolean resultado = banco.retirar(200, cuenta1);

        assertTrue(resultado);
        assertEquals(300, cuenta1.getSaldoActual());
    }

    @Test
    public void testRetirarSaldoInsuficiente() {

        boolean resultado = banco.retirar(500, cuenta1);

        assertFalse(resultado);
        assertEquals(0, cuenta1.getSaldoActual());
    }

    @Test
    public void testRetirarMontoNegativo() {

        banco.depositar(500, cuenta1);

        boolean resultado = banco.retirar(-100, cuenta1);

        assertFalse(resultado);
        assertEquals(500, cuenta1.getSaldoActual());
    }

    @Test
    public void testTransferir() {

        banco.depositar(1000, cuenta1);

        boolean resultado = banco.transferir(
            300,
            cuenta1,
            cuenta2
        );

        assertTrue(resultado);
        assertEquals(700, cuenta1.getSaldoActual());
        assertEquals(300, cuenta2.getSaldoActual());
    }

    @Test
    public void testTransferirSaldoInsuficiente() {

        banco.depositar(100, cuenta1);

        boolean resultado = banco.transferir(
            500,
            cuenta1,
            cuenta2
        );

        assertFalse(resultado);
        assertEquals(100, cuenta1.getSaldoActual());
        assertEquals(0, cuenta2.getSaldoActual());
    }

    @Test
    public void testTransferirMontoNegativo() {

        banco.depositar(500, cuenta1);

        boolean resultado = banco.transferir(
            -100,
            cuenta1,
            cuenta2
        );

        assertFalse(resultado);
        assertEquals(500, cuenta1.getSaldoActual());
        assertEquals(0, cuenta2.getSaldoActual());
    }
}
