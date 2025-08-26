public class Consulta {
    private String medico;
    private String especialidade;
    private String data;
    private double valor;

    public Consulta() {}

    public Consulta(String medico, String especialidade, String data, double valor) {
        this.medico = medico;
        this.especialidade = especialidade;
        this.data = data;
        this.valor = valor;
    }

    public void agendarConsulta() {
        System.out.println("Agendando consulta com Dr(a). " + medico + " em " + data);
    }

    public void realizarConsulta() {
        System.out.println("Consulta realizada com Dr(a). " + medico);
    }
}
