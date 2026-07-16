package POO.modificadorFinal.model;

public final class Comprador {
    private String nome;
    private int idade;

    public Comprador(){}

    public Comprador(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Comprador{" +
                "nome = '" + nome + '\'' +
                ", idade = " + idade +
                '}';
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
}
