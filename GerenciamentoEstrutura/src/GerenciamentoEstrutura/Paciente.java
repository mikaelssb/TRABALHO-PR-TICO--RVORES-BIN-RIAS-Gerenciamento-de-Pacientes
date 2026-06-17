package GerenciamentoEstrutura;

public class Paciente {

    int numeroProntuario;
    String nome;
    int idade;
    String especialidade;
    String dataConsulta;

    public Paciente(int numeroProntuario, String nome, int idade, String especialidade, String dataConsulta) {
        this.numeroProntuario = numeroProntuario;
        this.nome = nome;
        this.idade = idade;
        this.especialidade = especialidade;
        this.dataConsulta = dataConsulta;
    }

    public void exibir() {
        System.out.println("-----------------------------");
        System.out.println("Prontuario : " + numeroProntuario);
        System.out.println("Nome       : " + nome);
        System.out.println("Idade      : " + idade);
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Consulta   : " + dataConsulta);
        System.out.println("-----------------------------");
    }
}