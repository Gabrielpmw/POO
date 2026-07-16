package POO.enumerador.model;

public class Cliente {
    private String nome;
    private TipoPessoa tipo;

    public Cliente(String nome, TipoPessoa tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome = '" + this.nome + '\'' +
                ", tipo = " + this.tipo.getNome() +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoPessoa getTipo() {
        return tipo;
    }

    public void setTipo(TipoPessoa tipo) {
        this.tipo = tipo;
    }
}
