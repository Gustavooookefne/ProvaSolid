package org.example.service.formasDePagamento;

public class Credito extends SemDesconto implements Desconto {

    @Override
    public double calcular (double valorBruto){
        return valorBruto * 1.05;
    }
}
