package br.com.esteticalia.model;

public class Cliente {

    private int id_cliente;
    private String nome_cliente;
    private String sobrenome_cliente;
    private String fone_cliente;
    private String email_cliente;
    private String data_cadastro_cliente;

    public Cliente() {

    }

    public Cliente(
            String nome_cliente,
            String sobrenome_cliente,
            String fone_cliente,
            String email_cliente,
            String data_cadastro_cliente) {

        this.nome_cliente = nome_cliente;
        this.sobrenome_cliente = sobrenome_cliente;
        this.fone_cliente = fone_cliente;
        this.email_cliente = email_cliente;
        this.data_cadastro_cliente = data_cadastro_cliente;

    }

    @Override
    public String toString() {
        return nome_cliente + " " + sobrenome_cliente;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome_cliente() {
        return nome_cliente;
    }

    public void setNome_cliente(String nome_cliente) {
        this.nome_cliente = nome_cliente;
    }

    public String getSobrenome_cliente() {
        return sobrenome_cliente;
    }

    public void setSobrenome_cliente(String sobrenome_cliente) {
        this.sobrenome_cliente = sobrenome_cliente;
    }

    public String getFone_cliente() {
        return fone_cliente;
    }

    public void setFone_cliente(String fone_cliente) {
        this.fone_cliente = fone_cliente;
    }

    public String getEmail_cliente() {
        return email_cliente;
    }

    public void setEmail_cliente(String email_cliente) {
        this.email_cliente = email_cliente;
    }

    public String getData_cadastro_cliente() {
        return data_cadastro_cliente;
    }

    public void setData_cadastro_cliente(String data_cadastro_cliente) {
        this.data_cadastro_cliente = data_cadastro_cliente;
    }

}
