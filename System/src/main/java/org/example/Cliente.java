package org.example;

public abstract class Cliente {

    private String nome;
    private double valorCompra;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public abstract double calcularCashback();

    public String getTipo() {
        return "Cliente Comum";
    }

    public String getStatusCashback() {
        return getTipo() + "{" +
                "nome='" + this.nome + '\'' +
                ", valorCompra=" + this.valorCompra +
                ", cashback=R$" + String.format("%.2f", this.calcularCashback()) +
                '}';
    }
}