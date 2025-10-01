package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Projeto {
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusProjeto status;
    private Usuario gerente;
    private List<Tarefa> tarefas;

    public Projeto(String nome, String descricao, LocalDate dataInicio, LocalDate dataFim, Usuario gerente) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.gerente = gerente;
        this.status = StatusProjeto.PLANEJADO;
        this.tarefas = new ArrayList<>();
    }

    // Getters
    public String getNome() { return nome; }
    public StatusProjeto getStatus() { return status; }
    public Usuario getGerente() { return gerente; }
    public List<Tarefa> getTarefas() { return tarefas; }

    public void setStatus(StatusProjeto status) { this.status = status; }
    public void adicionarTarefa(Tarefa tarefa) { tarefas.add(tarefa); }

    @Override
    public String toString() {
        return "Projeto: " + nome + " | Status: " + status + " | Gerente: " + gerente.getNome();
    }
 
    // Atributo
    private List<Equipe> equipes = new ArrayList<>();

    // Método para adicionar equipe
    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    // Getter
    public List<Equipe> getEquipes() {
        return equipes;
    }
}