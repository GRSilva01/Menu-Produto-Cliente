package br.com.devsdoagi.OrientacaoObjetos.Exerc02;

import java.util.List;

public class Compra {
    private Cliente cliente;
    private List<Produto> compras;


    public Compra(Cliente cliente, List<Produto> compras){
        this.cliente = cliente;
        this.compras = compras;
    }
}
