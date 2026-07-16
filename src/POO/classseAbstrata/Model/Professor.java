package POO.classseAbstrata.Model;

public class Professor extends Pessoa{
    private String especialidade;
    private String titulo;

    public Professor(String nome, int idade, char sexo, String email, String especialidade, String titulo) {
        super(nome, idade, sexo, email);
        this.especialidade = especialidade;
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "nome = '" + super.getNome() + '\'' +
                ", idade = '" + super.getIdade() + '\'' +
                ", sexo = '" + super.getSexo() + '\'' +
                ", e-mail = '" + super.getEmail() + '\'' +
                ", especialidade = '" + this.especialidade + '\'' +
                ", título = '" + this.especialidade + '\'' +
                '}';
    }

    @Override
    public void identificacao() {
        System.out.println("Nome: " + super.getNome());
        System.out.println("E-mail: " + super.getEmail());
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
