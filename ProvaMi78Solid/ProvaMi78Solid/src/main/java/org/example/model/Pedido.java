package org.example.model;

public class Pedido {
    private String id;
    private double valorBruto;
    private double valorLimpo;
    private org.example.model.TipoDeDesconto desconto;
    private int quantidade;
    private boolean isPago;
    private String emailCliete;

    public void setId(String id) {
    }

    public void setValorBruto(double valorBruto) {
    }

    public void setDesconto(org.example.model.TipoDeDesconto tipoDeDesconto) {
    }

    public void setQuantidade(int quantidade) {
    }

    public void setPago(boolean pago) {

    }

    public org.example.model.TipoDeDesconto getDesconto(){
        return null;
    }

    public double getValorBruto(){
        return 0;
    }

    public void setValorLimpo(double valorLimpo) {
    }

    public void setEmailCliete(String emailCliete) {

    }
}
