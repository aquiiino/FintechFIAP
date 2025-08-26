public class CarteiraSaude {
    private double saldo;
    private double cashback;

    public CarteiraSaude() {}

    public CarteiraSaude(double saldo, double cashback) {
        this.saldo = saldo;
        this.cashback = cashback;
    }

    public void adicionarSaldo(double valor) {
        System.out.println("Adicionando R$" + valor + " à carteira de saúde.");
    }

    public void usarCashback() {
        System.out.println("Usando cashback de R$" + cashback);
    }
}

