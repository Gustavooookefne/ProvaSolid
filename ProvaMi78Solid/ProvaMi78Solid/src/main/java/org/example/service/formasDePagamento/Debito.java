package org.example.service.formasDePagamento;

public class Debito extends SemDesconto implements Desconto {

    @Override
    public double calcular (double valorBruto){
        return valorBruto * 1;
    }
}
