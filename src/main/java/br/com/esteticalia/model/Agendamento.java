package br.com.esteticalia.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

// Classe Agendamento - Etapa 3
// Simulação de dados sem persistência em banco
public class Agendamento {

    private int id_agendamento;

    private Cliente cliente;
    private Profissional profissional;

    private String nomeCliente;
    private String foneCliente;
    private LocalDate dataAgendamento;
    private LocalTime horaInicio;
    private double valor_total = 0.0;
    private String statusPagamento;
    private boolean enviadoParaCaixa = false;

    private List<ItemAgendamento> itens = new ArrayList<>();

    public void adicionarServico(Servico servico,
            Profissional profissional) {

        if (profissional != null) {

        }

        ItemAgendamento item = new ItemAgendamento(servico,
                profissional);

        item.setAgendamento(this);

        itens.add(item);

        valor_total += servico.getValor_servico();

    }

    public boolean isEnviadoParaCaixa() {
        return enviadoParaCaixa;
    }

    public void setEnviadoParaCaixa(boolean enviadoParaCaixa) {
        this.enviadoParaCaixa = enviadoParaCaixa;
    }

    public Agendamento() {
        this.statusPagamento = "pendente";
        this.valor_total = 0.0;

    }

    public LocalTime getHoraFim() {
        return horaInicio.plusMinutes(getDuracaoTotal());
    }

    public int getId_agendamento() {
        return id_agendamento;
    }

    public void setId_agendamento(int id_agendamento) {
        this.id_agendamento = id_agendamento;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getFoneCliente() {
        return foneCliente;
    }

    public void setFoneCliente(String foneCliente) {
        this.foneCliente = foneCliente;
    }

    public LocalDate getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDate dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;

    }

    public double getValor_total() {
        return valor_total;

    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }

    public List<ItemAgendamento> getItens() {
        return itens;
    }

    public void setItens(List<ItemAgendamento> itens) {
        this.itens = itens;
    }

    public int getDuracaoTotal() {
        int total = 0;
        for (ItemAgendamento item : itens) {
            total += item.getDuracao();
        }
        return total;
    }

    public String getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

}
