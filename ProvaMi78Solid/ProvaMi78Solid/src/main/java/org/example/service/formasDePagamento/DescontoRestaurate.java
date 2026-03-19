package org.example.service.formasDePagamento;

import org.example.model.TipoDeDesconto;

public class DescontoRestaurate {

    public static SemDesconto criarDesconto(TipoDeDesconto tipoDeDesconto) throws IllegalAccessException {
        if (tipoDeDesconto == null){
            return new SemDesconto();
        }
        return switch (tipoDeDesconto){
            case CREDITO -> new org.example.service.formasDePagamento.Credito();
            case DEBITO -> new org.example.service.formasDePagamento.Debito();
            case PIX -> new org.example.service.formasDePagamento.Pix();
            case ESPECIE -> new org.example.service.formasDePagamento.Especie();

            default -> throw new IllegalAccessException("Desconto de Tipo" + tipoDeDesconto + "é invalido");
        };
    }
}
