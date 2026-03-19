package org.example.model;

public enum TipoDeDesconto {

    DEBITO("Debito"),
    CREDITO("Credito"),
    PIX("Pix"),
    ESPECIE("Especie");

    private String nome;

    TipoDeDesconto(String debito) {
    }

    public String getNome(TipoDeDesconto tipoDeDesconto){
        return tipoDeDesconto.nome;
    }
}
