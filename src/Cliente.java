public class Cliente extends Pessoa {
    private String cpf;
    private String email;

    public Cliente() {}

    public Cliente(String nome, String cpf, String email, int idade) {
        super(nome, idade); // chama construtor da superclasse
        this.cpf = cpf;
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void cadastrarCliente() {
        System.out.println("Cadastrando cliente: " + getNome());
    }

    public void atualizarDados() {
        System.out.println("Atualizando dados do cliente: " + getNome());
    }
}

