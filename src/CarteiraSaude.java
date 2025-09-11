public class CarteiraSaude {
    private double saldo;
    private double cashback;

    public CarteiraSaude() {}

    public CarteiraSaude(double saldo, double cashback) {
        this.saldo = saldo;
        this.cashback = cashback;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getCashback() {
        return cashback;
    }

    public void setCashback(double cashback) {
        this.cashback = cashback;
    }

    public void adicionarSaldo(double valor) {
        saldo += valor;
        System.out.println("Saldo atualizado: R$" + saldo);
    }

    public void usarCashback() {
        saldo += cashback;
        cashback = 0;
        System.out.println("Cashback usado! Saldo atual: R$" + saldo);
    }
}

