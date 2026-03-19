package org.example.service.formasDePagamento;

public class Pix extends SemDesconto implements Desconto {

    @Override
    public double calcular(double valorBruto){
        return valorBruto * 0.90;
    }

}
