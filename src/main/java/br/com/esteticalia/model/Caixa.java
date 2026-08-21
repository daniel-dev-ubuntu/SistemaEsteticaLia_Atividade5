package br.com.esteticalia.model;

public class Caixa {

    private int id_caixa;
    private Profissional profissional;
    private Agendamento agendamento;
    private String descricao;
    private String data_hora_caixa;
    private String tipo_caixa;
    private double valor_caixa;

    public Caixa() {

    }

    public Caixa(
            Profissional profissional,
            Agendamento agendamento,
            String descricao,
            String data_hora_caixa,
            String tipo_caixa,
            double valor_caixa) {

        this.profissional = profissional;
        this.agendamento = agendamento;
        this.descricao = descricao;
        this.data_hora_caixa = data_hora_caixa;
        this.tipo_caixa = tipo_caixa;
        this.valor_caixa = valor_caixa;

    }

    @Override
    public String toString() {
        return descricao + " - " + tipo_caixa + " - R$ " + valor_caixa;
    }

    public int getId_caixa() {
        return id_caixa;
    }

    public void setId_caixa(int id_caixa) {
        this.id_caixa = id_caixa;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getData_hora_caixa() {
        return data_hora_caixa;
    }

    public void setData_hora_caixa(String data_hora_caixa) {
        this.data_hora_caixa = data_hora_caixa;
    }

    public String getTipo_caixa() {
        return tipo_caixa;
    }

    public void setTipo_caixa(String tipo_caixa) {
        this.tipo_caixa = tipo_caixa;
    }

    public double getValor_caixa() {
        return valor_caixa;
    }

    public void setValor_caixa(double valor_caixa) {
        this.valor_caixa = valor_caixa;
    }

}
