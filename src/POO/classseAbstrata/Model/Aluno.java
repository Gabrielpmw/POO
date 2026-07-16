package POO.classseAbstrata.Model;

public class Aluno extends Pessoa{
    private String curso;
    private int matricula;

    public Aluno(String nome, int idade, char sexo, String email, String curso, int matricula) {
        super(nome, idade, sexo, email);
        this.curso = curso;
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Aluno {" +
                "nome = '" + super.getNome() + '\'' +
                ", idade = '" + super.getIdade() + '\'' +
                ", sexo = '" + super.getSexo() + '\'' +
                ", e-mail = '" + super.getEmail() + '\'' +
                ", curso = '" + this.curso + '\'' +
                ", matrícula = " + this.matricula +
                '}';
    }

    @Override
    public void identificacao() {
        System.out.println("Nome: " + super.getNome());
        System.out.println("e-mail: " + super.getEmail());
        System.out.println("matrícula: " + this.matricula);
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
