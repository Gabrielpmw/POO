package Colecoes.hash.model;

public class Pessoa {
    private String nome;
    private int idade;
    private char sexo;
    private String cpf;

    public Pessoa(String nome, int idade, char sexo, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome = '" + nome + '\'' +
                ", idade = " + idade +
                ", sexo = " + sexo +
                ", cpf = " + cpf +
                '}';
    }

    // Refleximo: x.equal(x) tem que ser true para tudo que for diferente de null
    // Simétrico: para x e y diferentes de null, se x.equals(y) == true logo, y.equals(x) == true
    // Transitividade: para x,y,z diferentes de null, se x.equal(y) == true, e x.equals(z) == true logo y.equals(z) == true
    // Consistente: x.equals(x) sempre retorna true se x for diferente de nul
    // para x diferente de null, x.equals(null) tem que retornar false
    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (this.getClass() != obj.getClass()) return false;

        Pessoa pessoa = (Pessoa) obj;
        if (pessoa.getCpf() == this.cpf && pessoa.getCpf() != null && this.getCpf() != null) return true;

        return false;
    }

    // se x.equals(y) == true, então y.hashCode ==  x.hashCode()
    // se y.hasCode() == x.hashCode(), não nescessariamente y.equals(x) tem que ser true
    // se x.equals(y) == false, então y.hashCode() != x.hashCode()
    // se y.hashCode() != x.hashCode, então x.equals(y) == false
    @Override
    public int hashCode() {
        return cpf == null ?0: this.cpf.hashCode();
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
