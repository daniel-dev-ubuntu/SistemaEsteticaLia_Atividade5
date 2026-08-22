package br.com.esteticalia.model;

public class Profissional {

    private int id_profissional;
    private String nome_prof;
    private String sobrenome_prof;
    private String endereco_prof;
    private String fone_prof;
    private String email_prof;
    private String cpf_prof;
    private String especialidade_prof;
    private String status_prof;
    private double percentual_comissao;

    public Profissional() {

    }

    public Profissional(String nome_prof,
            String sobrenome_prof,
            String endereco_prof,
            String fone_prof,
            String email_prof,
            String cpf_prof,
            String especialidade_prof,
            double percentual_comissao,
            String status_prof) {

        this.nome_prof = nome_prof;
        this.sobrenome_prof = sobrenome_prof;
        this.endereco_prof = endereco_prof;
        this.fone_prof = fone_prof;
        this.email_prof = email_prof;
        this.cpf_prof = cpf_prof;
        this.especialidade_prof = especialidade_prof;
        this.percentual_comissao = percentual_comissao;
        this.status_prof = status_prof;

    }

    @Override
    public String toString() {
        return nome_prof + " (" + especialidade_prof + ")";

    }

    public int getId_profissional() {
        return id_profissional;
    }

    public void setId_profissional(int id_profissional) {
        this.id_profissional = id_profissional;
    }

    public String getNome_prof() {
        return nome_prof;
    }

    public void setNome_prof(String nome_prof) {
        this.nome_prof = nome_prof;
    }

    public String getSobrenome_prof() {
        return sobrenome_prof;
    }

    public void setSobrenome_prof(String sobrenome_prof) {
        this.sobrenome_prof = sobrenome_prof;
    }

    public String getEndereco_prof() {
        return endereco_prof;
    }

    public void setEndereco_prof(String endereco_prof) {
        this.endereco_prof = endereco_prof;
    }

    public String getFone_prof() {
        return fone_prof;
    }

    public void setFone_prof(String fone_prof) {
        this.fone_prof = fone_prof;
    }

    public String getEmail_prof() {
        return email_prof;
    }

    public void setEmail_prof(String email_prof) {
        this.email_prof = email_prof;
    }

    public String getCpf_prof() {
        return cpf_prof;
    }

    public void setCpf_prof(String cpf_prof) {
        this.cpf_prof = cpf_prof;
    }

    public String getEspecialidade_prof() {
        return especialidade_prof;
    }

    public void setEspecialidade_prof(String especialidade_prof) {
        this.especialidade_prof = especialidade_prof;
    }

    public String getStatus_prof() {
        return status_prof;
    }

    public void setStatus_prof(String status_prof) {
        this.status_prof = status_prof;
    }

    public double getPercentual_comissao() {
        return percentual_comissao;
    }

    public void setPercentual_comissao(double percentual_comissao) {
        this.percentual_comissao = percentual_comissao;
    }

}
