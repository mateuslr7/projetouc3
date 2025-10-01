package model;

import java.time.LocalDate;

public class Tarefa {
    private String descricao;
    private LocalDate prazo;
    private Prioridade prioridade;
    private StatusTarefa status;
    private Usuario responsavel;
    private Projeto projeto;

    public Tarefa(String descricao, LocalDate prazo, Prioridade prioridade, Usuario responsavel, Projeto projeto) {
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.responsavel = responsavel;
        this.projeto = projeto;
        this.status = StatusTarefa.PENDENTE;
    }

    // Getters
    public String getDescricao() { return descricao; }
    public LocalDate getPrazo() { return prazo; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusTarefa getStatus() { return status; }
    public Usuario getResponsavel() { return responsavel; }
    public Projeto getProjeto() { return projeto; }

    public void setStatus(StatusTarefa status) { this.status = status; }

    @Override
    public String toString() {
        return "Tarefa: " + descricao + " | Status: " + status + " | Responsável: " + responsavel.getNome();
    }
}