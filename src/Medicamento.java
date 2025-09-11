public class Medicamento {
    private String nome;
    private double preco;
    private boolean generico;

    public Medicamento() {}

    public Medicamento(String nome, double preco, boolean generico) {
        this.nome = nome;
        this.preco = preco;
        this.generico = generico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isGenerico() {
        return generico;
    }

    public void setGenerico(boolean generico) {
        this.generico = generico;
    }

    public void comprarMedicamento() {
        System.out.println("Comprando medicamento: " + nome + " por R$" + preco);
    }

    public void parcelarCompra() {
        System.out.println("Parcelando compra do medicamento: " + nome);
    }
}


