package com.invictus.api.model;

public enum PlanoEnum {
    RECRUTA("Recruta", 197.0),
    SOLDADO("Soldado", 397.0),
    COMANDANTE("Comandante", 697.0);
    
    private final String nome;
    private final Double preco;
    
    PlanoEnum(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }
    
    public String getNome() {
        return nome;
    }
    
    public Double getPreco() {
        return preco;
    }
}