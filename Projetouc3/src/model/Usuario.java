package model;

public class Usuario {
    private String nome;
    private String cpf;
    private String email;
    private String login;
    private String senha;
    private Cargo cargo;

    public Usuario(String nome, String cpf, String email, String login, String senha, Cargo cargo) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.login = login;
        this.senha = senha;
        this.cargo = cargo;
    }

    // Getters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getLogin() { return login; }
    public Cargo getCargo() { return cargo; }
    public String getSenha() { return senha; }

    @Override
    public String toString() {
        return "Usuário: " + nome + " | Cargo: " + cargo;
    }
}