public class IAFinanceira {
    private String nomeAssistente;

    public IAFinanceira() {}

    public IAFinanceira(String nomeAssistente) {
        this.nomeAssistente = nomeAssistente;
    }

    public String getNomeAssistente() {
        return nomeAssistente;
    }

    public void setNomeAssistente(String nomeAssistente) {
        this.nomeAssistente = nomeAssistente;
    }

    public void analisarGastos() {
        System.out.println(nomeAssistente + " está analisando seus gastos em saúde...");
    }

    public void sugerirEconomia() {
        System.out.println(nomeAssistente + " sugere economizar comprando genéricos ou usando cashback.");
    }
}


