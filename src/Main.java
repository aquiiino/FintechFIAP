public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Danilo Aquino", "12345678900", "danilo.aquino@fiap.com.br", 22);
        cliente.cadastrarCliente();
        cliente.atualizarDados();

        CarteiraSaude carteira = new CarteiraSaude(200.0, 50.0);
        carteira.adicionarSaldo(100.0);
        carteira.usarCashback();

        Consulta consulta = new Consulta("Maria Souza", "Cardiologia", "22/08/2025", 150.0);
        consulta.agendarConsulta();
        consulta.realizarConsulta();

        Medicamento remedio = new Medicamento("Dipirona", 10.0, true);
        remedio.comprarMedicamento();
        remedio.parcelarCompra();

        IAFinanceira ia = new IAFinanceira("Assistente DB Health");
        ia.analisarGastos();
        ia.sugerirEconomia();
        //Essa classe e ideia da IA não sei se vou dar continuidade nas próximas atividades referente a fintech, ainda estou em dúvida
        //Lembrando que foi utilizado o this para o atributo do cliente = valor recebido na main
        //Não deixei comentado o que faz cada construtor e cada metodo porque acho que o nome já está bem explicativo
    }
}
