package POO.heranca.model;

public class Professor extends Pessoa{
    private String especialidade;

    public Professor(String nome, int idade, String especialidade) {
        super(nome, idade);
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "especialidade = '" + especialidade + '\'' +
                ", nome = '" + super.getNome() + '\'' +
                ", idade = " + super.getIdade() +
                '}';
    }
}
