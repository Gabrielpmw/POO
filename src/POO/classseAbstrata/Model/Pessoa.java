package POO.classseAbstrata.Model;

public abstract class Pessoa {
    private String nome;
    private int idade;
    private char sexo;
    private String email;

    public Pessoa(String nome, int idade, char sexo, String email) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Pessoa {" +
                " nome = '" + this.nome + '\'' +
                " email = '" + this.email + '\'' +
                ", idade = " + this.idade +
                ", sexo = " + this.sexo +
                '}';
    }

    public abstract void identificacao();

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
}
