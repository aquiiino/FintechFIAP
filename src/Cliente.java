public class Cliente {
    private String nome;
    private String cpf;
    private String email;
    private int idade;

    public Cliente() {}

    public Cliente(String nome, String cpf, String email, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.idade = idade;
    }

    public void cadastrarCliente() {
        System.out.println("Cadastrando cliente: " + nome);
    }

    public void atualizarDados() {
        System.out.println("Atualizando dados do cliente: " + nome);
    }
}

