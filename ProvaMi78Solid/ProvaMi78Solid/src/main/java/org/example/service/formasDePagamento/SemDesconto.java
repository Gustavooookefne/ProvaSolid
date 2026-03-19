package org.example.service.formasDePagamento;

public class SemDesconto implements org.example.service.formasDePagamento.Desconto{

    public double calcular(double valorBruto){
        return valorBruto;
    }
}
