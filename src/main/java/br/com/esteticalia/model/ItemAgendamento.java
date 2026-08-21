package br.com.esteticalia.model;

public class ItemAgendamento {

    private Agendamento agendamento;

    private Servico servico;
    private Profissional profissional;

    private double valor;
    private int duracao;
    private String status;
    public String getagendamentos_id_agendamento;

    public ItemAgendamento() {

    }

    public ItemAgendamento(Servico servico, Profissional profissional) {
        this.servico = servico;
        this.profissional = profissional;
        this.valor = servico.getValor_servico();
        this.duracao = servico.getDuracao_servico();

        this.status = "agendado";

    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
