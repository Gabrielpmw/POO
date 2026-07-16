package POO.polimorfismo.model;

public final class Computador extends Produto implements Taxavel {
    private static final double taxa = 0.15;

    public Computador(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double valorTaxa() {
        return Computador.taxa * super.getPreco();
    }

    @Override
    public String toString() {
        return "Computador{" +
                "nome = " + super.getNome() +
                ", preço = " + super.getPreco() +
                ", preço final = " + (super.getPreco() + valorTaxa()) +
                ", valor da taxa = " + valorTaxa() +
                '}';
    }

    public double getTaxa() {
        return Computador.taxa;
    }


}
