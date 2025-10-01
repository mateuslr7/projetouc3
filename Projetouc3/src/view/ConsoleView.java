package view;

import controller.GestaoController;

import java.util.Scanner;

public class ConsoleView {
    private GestaoController controller = new GestaoController();
    private Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        while (true) {
            System.out.println("=== SISTEMA DE GESTÃO DE PROJETOS ===");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Criar Projeto");
            System.out.println("3. Criar Equipe");
            System.out.println("4. Atribuir Equipe a Projeto");
            System.out.println("5. Criar Tarefa");
            System.out.println("6. Listar Projetos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> controller.cadastrarUsuario();
                case 2 -> controller.criarProjeto();
                case 3 -> controller.criarEquipe();
                case 4 -> controller.atribuirEquipeAProjeto();
                case 5 -> controller.criarTarefa();
                case 6 -> controller.listarProjetos();
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida!\n");
            }
        }
    }
}