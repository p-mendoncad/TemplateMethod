package org.example;

public class ClienteNaoAssinante extends Cliente {

    @Override
    public double calcularCashback() {
        return this.getValorCompra() * 0.02;
    }
}