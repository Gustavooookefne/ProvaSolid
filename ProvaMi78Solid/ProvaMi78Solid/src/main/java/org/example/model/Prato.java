package org.example.model;

public class Prato {
    private long id;
    private String nome;
    private double preco;
    private int estoque;

    public Prato(long id, String nome, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Prato(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void diminuirEstoque(int quantidade) {
        if(quantidade < estoque) throw new RuntimeException("Estoque esta com pouco produto");
        estoque -= estoque;
    }

    public void adicicionarEstoque(int quantidade){
        estoque += estoque;
    }

    @Override
    public String toString() {
        return nome + " | RS " + preco + " | Estoque: " + estoque;
    }
 }
