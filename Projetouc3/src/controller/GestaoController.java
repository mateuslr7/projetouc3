package controller;

import model.*;

import java.time.LocalDate;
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
        System.out.print("Data de início (AAAA-MM-DD): ");
        LocalDate inicio = LocalDate.parse(scanner.nextLine());
        System.out.print("Data de fim (AAAA-MM-DD): ");
        LocalDate fim = LocalDate.parse(scanner.nextLine());

        System.out.println("Escolha o gerente:");
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getCargo() == Cargo.GERENTE || usuarios.get(i).getCargo() == Cargo.ADMINISTRADOR) {
                System.out.println((i + 1) + ". " + usuarios.get(i).getNome());
            }
        }
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();

        Usuario gerente = usuarios.get(idx);
        Projeto projeto = new Projeto(nome, descricao, inicio, fim, gerente);
        projetos.add(projeto);
        System.out.println("Projeto criado com sucesso!\n");
    }

    public void listarProjetos() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.\n");
            return;
        }
        System.out.println("\n=== PROJETOS ===");
        for (Projeto p : projetos) {
            System.out.println(p);
        }
        System.out.println();
    }
}