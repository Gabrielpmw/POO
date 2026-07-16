package POO.polimorfismo.model;

public class Tomate extends Produto{
    public Tomate(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public String toString() {
        return "Tomate{" +
                "nome = " + super.getNome() +
                ", preço = " + super.getPreco() +
                '}';
    }
}
