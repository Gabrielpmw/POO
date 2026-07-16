package POO.metodos.model;

public class Estudante {
    private String nome;
    private int idade;

    public Estudante(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void imprimi(){
        System.out.println( "Estudante {" +
                "nome '" + this.nome + '\'' +
                ", idade = " + this.idade +
                '}');
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Estudante {" +
                "nome  '" + nome + '\'' +
                ", idade = " + idade +
                '}';
    }
}
