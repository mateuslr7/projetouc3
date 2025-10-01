package controller;

import model.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestaoController {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Projeto> projetos = new ArrayList<>();
    private List<Equipe> equipes = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Métodos de cadastro
    public void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.println("Cargo (1-Administrador, 2-Gerente, 3-Colaborador): ");
        int op = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        Cargo cargo = switch (op) {
            case 1 -> Cargo.ADMINISTRADOR;
            case 2 -> Cargo.GERENTE;
            default -> Cargo.COLABORADOR;
        };

        Usuario usuario = new Usuario(nome, cpf, email, login, senha, cargo);
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!\n");
    }

    public void criarProjeto() {
        if (usuarios.isEmpty()) {
            System.out.println("Cadastre um gerente primeiro!\n");
            return;
        }

        System.out.print("Nome do projeto: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        // Data de início com validação
        System.out.print("Data de início (AAAA-MM-DD, ex: 2025-10-05): ");
        String dataInicioStr = scanner.nextLine();
        LocalDate inicio;
        try {
            inicio = LocalDate.parse(dataInicioStr);
        } catch (DateTimeParseException e) {
            System.out.println("❌ Data de início inválida! Use o formato AAAA-MM-DD (ex: 2025-10-05).\n");
            return;
        }

        // Data de fim com validação
        System.out.print("Data de fim (AAAA-MM-DD, ex: 2025-12-31): ");
        String dataFimStr = scanner.nextLine();
        LocalDate fim;
        try {
            fim = LocalDate.parse(dataFimStr);
        } catch (DateTimeParseException e) {
            System.out.println("❌ Data de fim inválida! Use o formato AAAA-MM-DD (ex: 2025-12-31).\n");
            return;
        }

        System.out.println("Escolha o gerente:");
        List<Usuario> gerentesValidos = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getCargo() == Cargo.GERENTE || u.getCargo() == Cargo.ADMINISTRADOR) {
                gerentesValidos.add(u);
            }
        }

        if (gerentesValidos.isEmpty()) {
            System.out.println("Nenhum gerente disponível. Cadastre um usuário com cargo de Gerente ou Administrador.\n");
            return;
        }

        for (int i = 0; i < gerentesValidos.size(); i++) {
            System.out.println((i + 1) + ". " + gerentesValidos.get(i).getNome());
        }

        System.out.print("Número do gerente: ");
        int idx;
        try {
            idx = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido!\n");
            return;
        }

        if (idx < 1 || idx > gerentesValidos.size()) {
            System.out.println("Opção inválida!\n");
            return;
        }

        Usuario gerente = gerentesValidos.get(idx - 1);
        Projeto projeto = new Projeto(nome, descricao, inicio, fim, gerente);
        projetos.add(projeto);
        System.out.println("✅ Projeto criado com sucesso!\n");
    }

    public void criarEquipe() {
        if (usuarios.isEmpty()) {
            System.out.println("Cadastre usuários primeiro!\n");
            return;
        }

        System.out.print("Nome da equipe: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        Equipe equipe = new Equipe(nome, descricao);
        
        // Adicionar membros
        System.out.println("Escolha os membros (digite o número ou 0 para finalizar):");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i).getNome() + " (" + usuarios.get(i).getCargo() + ")");
        }

        while (true) {
            System.out.print("Número do membro (0 para sair): ");
            int num = Integer.parseInt(scanner.nextLine());
            if (num == 0) break;
            if (num >= 1 && num <= usuarios.size()) {
                equipe.adicionarMembro(usuarios.get(num - 1));
                System.out.println("✅ " + usuarios.get(num - 1).getNome() + " adicionado à equipe.");
            } else {
                System.out.println("Número inválido!");
            }
        }

        equipes.add(equipe);
        System.out.println("✅ Equipe '" + nome + "' criada com sucesso!\n");
    }

    public void atribuirEquipeAProjeto() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.\n");
            return;
        }
        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada. Crie uma equipe primeiro!\n");
            return;
        }

        // Escolher projeto
        System.out.println("Escolha o projeto:");
        for (int i = 0; i < projetos.size(); i++) {
            System.out.println((i + 1) + ". " + projetos.get(i).getNome());
        }
        System.out.print("Número do projeto: ");
        int idxProj = Integer.parseInt(scanner.nextLine());
        if (idxProj < 1 || idxProj > projetos.size()) {
            System.out.println("Opção inválida!\n");
            return;
        }
        Projeto projeto = projetos.get(idxProj - 1);

        // Escolher equipe
        System.out.println("Escolha a equipe:");
        for (int i = 0; i < equipes.size(); i++) {
            System.out.println((i + 1) + ". " + equipes.get(i).getNome());
        }
        System.out.print("Número da equipe: ");
        int idxEq = Integer.parseInt(scanner.nextLine());
        if (idxEq < 1 || idxEq > equipes.size()) {
            System.out.println("Opção inválida!\n");
            return;
        }
        Equipe equipe = equipes.get(idxEq - 1);

        // Atribuir
        projeto.adicionarEquipe(equipe);
        System.out.println("✅ Equipe '" + equipe.getNome() + "' atribuída ao projeto '" + projeto.getNome() + "'!\n");
    }

    public void criarTarefa() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado. Crie um projeto primeiro!\n");
            return;
        }
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado. Cadastre um usuário primeiro!\n");
            return;
        }

        // Escolher projeto
        System.out.println("Escolha o projeto:");
        for (int i = 0; i < projetos.size(); i++) {
            System.out.println((i + 1) + ". " + projetos.get(i).getNome());
        }
        System.out.print("Número do projeto: ");
        int idxProj;
        try {
            idxProj = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido!\n");
            return;
        }
        if (idxProj < 1 || idxProj > projetos.size()) {
            System.out.println("Opção inválida!\n");
            return;
        }
        Projeto projeto = projetos.get(idxProj - 1);

        // Escolher responsável (só colaboradores e gerentes)
        System.out.println("Escolha o responsável pela tarefa:");
        List<Usuario> membros = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getCargo() == Cargo.COLABORADOR || u.getCargo() == Cargo.GERENTE || u.getCargo() == Cargo.ADMINISTRADOR) {
                membros.add(u);
            }
        }
        for (int i = 0; i < membros.size(); i++) {
            System.out.println((i + 1) + ". " + membros.get(i).getNome() + " (" + membros.get(i).getCargo() + ")");
        }
        System.out.print("Número do responsável: ");
        int idxResp;
        try {
            idxResp = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido!\n");
            return;
        }
        if (idxResp < 1 || idxResp > membros.size()) {
            System.out.println("Opção inválida!\n");
            return;
        }
        Usuario responsavel = membros.get(idxResp - 1);

        // Descrição e prazo
        System.out.print("Descrição da tarefa: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Prazo (AAAA-MM-DD, ex: 2025-11-15): ");
        String prazoStr = scanner.nextLine();
        LocalDate prazo;
        try {
            prazo = LocalDate.parse(prazoStr);
        } catch (DateTimeParseException e) {
            System.out.println("❌ Prazo inválido! Use o formato AAAA-MM-DD.\n");
            return;
        }

        // Prioridade
        System.out.println("Prioridade (1-Baixa, 2-Média, 3-Alta): ");
        int prioOp = scanner.nextInt();
        scanner.nextLine();
        Prioridade prioridade = switch (prioOp) {
            case 1 -> Prioridade.BAIXA;
            case 2 -> Prioridade.MEDIA;
            default -> Prioridade.ALTA;
        };

        // Criar tarefa
        Tarefa tarefa = new Tarefa(descricao, prazo, prioridade, responsavel, projeto);
        projeto.adicionarTarefa(tarefa);
        System.out.println("✅ Tarefa criada com sucesso!\n");
    }

    public void listarProjetos() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.\n");
            return;
        }
        System.out.println("\n=== PROJETOS ===");
        for (Projeto p : projetos) {
            System.out.println(p);
            if (!p.getEquipes().isEmpty()) {
                System.out.println("   Equipes:");
                for (Equipe e : p.getEquipes()) {
                    System.out.println("     - " + e.getNome());
                }
            }
            if (!p.getTarefas().isEmpty()) {
                System.out.println("   Tarefas:");
                for (Tarefa t : p.getTarefas()) {
                    System.out.println("     - " + t.getDescricao() + " | Responsável: " + t.getResponsavel().getNome() + " | Status: " + t.getStatus());
                }
            }
        }
        System.out.println();
    }
}