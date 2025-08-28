package br.com.devsdoagi.OrientacaoObjetos.Exerc02;

//import java.util.Scanner;

import java.util.Set;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;


    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque (int quantidade){
        this.quantidade+=quantidade;
    }

    public void removerEstoque (int quantidade){
        this.quantidade -= quantidade;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
