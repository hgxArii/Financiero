package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Cliente;

public class Banco {

    private int ultimoCodigo = 1000;

    // Constructor vacío
    public Banco() {
    }

    public int getUltimoCodigo() {
        return ultimoCodigo;
    }

    public void setUltimoCodigo(int ultimoCodigo) {
        this.ultimoCodigo = ultimoCodigo;
    }

    // Crear cuenta
    public Cuenta crearCuenta(Cliente cliente) {

        String codigoStr = ultimoCodigo + "";

        ultimoCodigo++;

        Cuenta cuenta = new Cuenta(codigoStr);
        cuenta.setPropietario(cliente);

        return cuenta;
    }

    // Depositar dinero
    public boolean depositar(double monto, Cuenta cuenta) {

        if (cuenta != null && monto > 0) {

            double nuevoSaldo = cuenta.getSaldoActual() + monto;

            cuenta.setSaldoActual(nuevoSaldo);

            return true;
        }

        return false;
    }

    // Retirar dinero
    public boolean retirar(double monto, Cuenta cuenta) {

        if (cuenta != null && monto > 0
                && monto <= cuenta.getSaldoActual()) {

            double nuevoSaldo = cuenta.getSaldoActual() - monto;

            cuenta.setSaldoActual(nuevoSaldo);

            return true;
        }

        return false;
    }

    // Transferir dinero
    public boolean transferir(double monto, Cuenta origen, Cuenta destino) {

        if (origen == null || destino == null || origen == destino) {
            return false;
        }

        if (monto <= 0 || monto > origen.getSaldoActual()) {
            return false;
        }

        boolean retiroExitoso = retirar(monto, origen);

        if (retiroExitoso) {
            boolean depositoExitoso = depositar(monto, destino);

            if (!depositoExitoso) {
                depositar(monto, origen);
                return false;
            }

            return true;
        }

        return false;
    }
}
