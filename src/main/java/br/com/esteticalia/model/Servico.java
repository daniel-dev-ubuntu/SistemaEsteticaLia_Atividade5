package br.com.esteticalia.model;

public class Servico {

    private int id_servico;
    private String nome_servico;
    private String descricao_servico;
    private double valor_servico;
    private int duracao_servico;
    private boolean ativo_servico;
    private String tipo_servico;
    private Profissional profissional;

    public Servico() {
    }

    @Override
    public String toString() {
        if (profissional != null) {

            return nome_servico + " - " + profissional.getNome_prof()
                    + " - R$ " + valor_servico;
        }
        return nome_servico + " - R$ " + valor_servico;
    }

    public int getId_servico() {
        return id_servico;
    }

    public void setId_servico(int id_servico) {
        this.id_servico = id_servico;
    }

    public String getNome_servico() {
        return nome_servico;
    }

    public void setNome_servico(String nome_servico) {
        this.nome_servico = nome_servico;
    }

    public String getDescricao_servico() {
        return descricao_servico;
    }

    public void setDescricao_servico(String descricao_servico) {
        this.descricao_servico = descricao_servico;
    }

    public double getValor_servico() {
        return valor_servico;
    }

    public void setValor_servico(double valor_servico) {
        this.valor_servico = valor_servico;
    }

    public int getDuracao_servico() {
        return duracao_servico;
    }

    public void setDuracao_servico(int duracao_servico) {
        this.duracao_servico = duracao_servico;
    }

    public boolean isAtivo_servico() {
        return ativo_servico;
    }

    public void setAtivo_servico(boolean ativo_servico) {
        this.ativo_servico = ativo_servico;
    }

    public String getTipo_servico() {
        return tipo_servico;
    }

    public void setTipo_servico(String tipo_servico) {
        this.tipo_servico = tipo_servico;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public boolean getAtivo_servico() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
