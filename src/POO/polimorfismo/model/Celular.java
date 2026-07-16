package POO.polimorfismo.model;

public final class Celular extends Produto implements Taxavel{
    private static final double taxa = 0.1;

    public Celular(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double valorTaxa() {
        return Celular.taxa * super.getPreco();
    }

    @Override
    public String toString() {
        return "Celular{" +
                "nome = " + super.getNome() +
                ", preço = " + super.getPreco() +
                ", preço final = " + (super.getPreco() + valorTaxa()) +
                ", valor da taxa = " + valorTaxa() +
                '}';
    }

    public double getTaxa() {
        return Celular.taxa;
    }
}
