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

    public String getMedico() {
        return medico;
    }

    public void setMedico(String medico) {
        this.medico = medico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void agendarConsulta() {
        System.out.println("Agendando consulta com Dr(a). " + medico + " em " + data);
    }

    public void realizarConsulta() {
        System.out.println("Consulta realizada com Dr(a). " + medico);
    }
}

