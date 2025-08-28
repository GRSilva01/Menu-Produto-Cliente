package br.com.devsdoagi.OrientacaoObjetos.Exerc02;

public class Cliente {
    private String nomeCliente, email, cpf;

    public Cliente(String nomeCliente, String email, String cpf){
        this.nomeCliente = nomeCliente;
        this.email = email;
        this.cpf = cpf;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
