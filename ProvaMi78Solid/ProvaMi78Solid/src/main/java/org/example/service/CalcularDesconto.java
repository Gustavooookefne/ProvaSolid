package org.example.service;

import org.example.model.Pedido;
import org.example.service.formasDePagamento.Desconto;
import org.example.service.formasDePagamento.DescontoRestaurate;

public class CalcularDesconto {

    public Pedido calcularDesconto (Pedido pedido) throws IllegalAccessException {

        Desconto tipoDeDesconto = DescontoRestaurate.criarDesconto(pedido.getDesconto());

        var valorLimpo = tipoDeDesconto.calcular(pedido.getValorBruto());

        pedido.setValorLimpo(valorLimpo);

        return pedido;
    }
}
