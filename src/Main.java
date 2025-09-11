public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Danilo Aquino", "12345678900", "danilo.aquino@fiap.com.br", 22);
        cliente.cadastrarCliente();
        cliente.atualizarDados();

        CarteiraSaude carteira = new CarteiraSaude(200.0, 50.0);
        carteira.adicionarSaldo(100);
        carteira.usarCashback();
    }
}

