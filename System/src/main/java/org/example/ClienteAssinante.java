package org.example;

public class ClienteAssinante extends Cliente {

    @Override
    public double calcularCashback() {
        // Regra: 10% de cashback
        return this.getValorCompra() * 0.10;
    }

    @Override
    public String getTipo() {
        return "Cliente Assinante Premium";
    }
}
